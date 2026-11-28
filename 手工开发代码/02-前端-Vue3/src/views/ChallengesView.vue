<script setup>
import { ref, reactive, computed, watch, onMounted, onBeforeUnmount } from 'vue'
import { useRoute } from 'vue-router'
import AppNavbar from '@/components/AppNavbar.vue'
import AppFooter from '@/components/AppFooter.vue'
import { useAuthStore } from '@/stores/auth'
import { notify } from '@/utils/notify'
import {
  getQuestions,
  getQuestion,
  generateQuestion,
  deployQuestion,
  stopQuestion,
  submitAnswer,
  qwenChat
} from '@/api/ctf'

const auth = useAuthStore()
const route = useRoute()

// ============ 题目列表 ============
const challenges = ref([])
const loading = ref(true)
const filters = reactive({ type: '', difficulty: '', status: '', search: '' })

const filteredChallenges = computed(() => {
  const q = filters.search.trim().toLowerCase()
  return challenges.value.filter((c) => {
    const matchType = !filters.type || c.type === filters.type
    const matchDiff = !filters.difficulty || c.difficulty === filters.difficulty
    const matchStatus =
      !filters.status ||
      (filters.status === 'solved' && c.solved) ||
      (filters.status === 'unsolved' && !c.solved) ||
      (filters.status === 'attempted' && c.attempts > 0)
    const matchSearch = !q || c.title.toLowerCase().includes(q)
    return matchType && matchDiff && matchStatus && matchSearch
  })
})

const typeNames = { crypto: '密码学', web: 'Web安全', reverse: '逆向工程', misc: '杂项' }
const diffNames = { easy: '简单', medium: '中等', hard: '困难', expert: '专家' }

function parseLearning(str) {
  if (!str) return null
  try {
    return JSON.parse(str)
  } catch {
    return null
  }
}

function mapQuestion(q) {
  return {
    id: q.id,
    title: q.title || '未命名题目',
    type: (q.category || '').toLowerCase() || 'misc',
    difficulty: (q.difficulty || '').toLowerCase() || 'easy',
    points: q.score != null ? q.score : 100,
    description: q.description || '',
    hints: q.hints ? q.hints.split(/\r?\n/).filter((h) => h.trim()) : [],
    objectives: q.objectives ? q.objectives.split(/\r?\n/).filter((h) => h.trim()) : [],
    steps: q.steps ? q.steps.split(/\r?\n/).filter((h) => h.trim()) : [],
    learning: parseLearning(q.learning),
    solved: false,
    attempts: 0,
    solveCount: q.solvedCount != null ? q.solvedCount : 0,
    status: q.status || 'pending',
    deploymentPath: q.deploymentPath || null,
    containerPort: q.containerPort || 80,
    writeup: q.writeup || '',
    _fromBackend: true
  }
}

async function loadQuestions() {
  loading.value = true
  try {
    const list = await getQuestions()
    challenges.value = (Array.isArray(list) ? list : []).map(mapQuestion)
  } catch {
    challenges.value = []
  } finally {
    loading.value = false
  }
}

// ============ 详情弹窗 ============
const showModal = ref(false)
const currentChallenge = ref(null)
const flagInput = ref('')
const submitting = ref(false)
const aiInput = ref('')
const aiLoading = ref(false)
const aiResponse = ref('')

function openModal(id) {
  const c = challenges.value.find((x) => x.id === id)
  if (!c) return
  currentChallenge.value = c
  flagInput.value = ''
  aiResponse.value = ''
  showModal.value = true
  document.body.style.overflow = 'hidden'
}

function closeModal() {
  showModal.value = false
  document.body.style.overflow = ''
  stopPolling()
}

async function submitFlag() {
  const answer = flagInput.value.trim()
  if (!answer) return notify.error('提交失败', '请输入 Flag')
  if (!currentChallenge.value) return
  submitting.value = true
  try {
    const res = await submitAnswer({
      userId: auth.userId,
      questionId: currentChallenge.value.id,
      answer,
      timeSpent: 0
    })
    if (res && res.correct) {
      notify.success('恭喜！', 'Flag 正确，挑战完成！')
      currentChallenge.value.solved = true
      currentChallenge.value.solveCount += 1
      closeModal()
    } else {
      notify.error('提交失败', 'Flag 不正确，请重试')
      currentChallenge.value.attempts += 1
    }
  } catch {
    /* 已由拦截器提示 */
  } finally {
    submitting.value = false
  }
}

async function askAI() {
  const question = aiInput.value.trim()
  if (!question) return
  aiLoading.value = true
  try {
    const data = await qwenChat(
      `CTF挑战题目: ${currentChallenge.value ? currentChallenge.value.title : '未知'}\n用户问题: ${question}\n请提供解题思路和提示。`
    )
    aiResponse.value = (data && data.response) || '（无响应）'
  } catch {
    aiResponse.value = ''
  } finally {
    aiLoading.value = false
    aiInput.value = ''
  }
}

// ============ 部署 / 停止 ============
const deploying = ref(false)
let pollTimer = null

async function deploy() {
  const c = currentChallenge.value
  if (!c || !c._fromBackend) return notify.error('无法部署', '请从后端加载真实题目')
  deploying.value = true
  c.status = 'deploying'
  try {
    await deployQuestion(c.id)
    notify.info('部署任务已提交', '正在后台构建并启动靶场，请稍候...')
    startPolling()
  } catch {
    c.status = 'pending'
  } finally {
    deploying.value = false
  }
}

function startPolling() {
  stopPolling()
  let attempts = 0
  pollTimer = setInterval(async () => {
    attempts++
    if (attempts >= 120) {
      stopPolling()
      if (currentChallenge.value) currentChallenge.value.status = 'deploy_failed'
      notify.error('部署超时', '部署耗时过长，请稍后刷新查看状态')
      return
    }
    try {
      const q = await getQuestion(currentChallenge.value.id)
      const c = currentChallenge.value
      c.status = q.status || 'pending'
      c.deploymentPath = q.deploymentPath || null
      c.containerPort = q.containerPort || 80
      if (q.status === 'deployed') {
        stopPolling()
        notify.success('部署成功', '靶场已启动，可访问体验')
      } else if (q.status === 'deploy_failed') {
        stopPolling()
        notify.error('部署失败', '请检查 Docker 环境或题目构建脚本')
      }
    } catch {
      /* 忽略单次网络抖动 */
    }
  }, 2000)
}

function stopPolling() {
  if (pollTimer) {
    clearInterval(pollTimer)
    pollTimer = null
  }
}

async function stop() {
  const c = currentChallenge.value
  if (!c || !c._fromBackend) return
  try {
    await stopQuestion(c.id)
    c.status = 'stopped'
    notify.success('已停止', '靶场已停止运行')
  } catch {
    /* 已提示 */
  }
}

const statusMap = {
  pending: { text: '未部署', color: '#6e6e73', bg: '#f5f5f7', icon: 'fa-circle' },
  deployed: { text: '已部署', color: '#34c759', bg: '#e8f8ee', icon: 'fa-check-circle' },
  stopped: { text: '已停止', color: '#ff9500', bg: '#fff4e5', icon: 'fa-pause-circle' },
  deploying: { text: '部署中', color: '#007aff', bg: '#e8f1fd', icon: 'fa-spinner fa-spin' },
  deploy_failed: { text: '部署失败', color: '#ff3b30', bg: '#fdeaea', icon: 'fa-times-circle' }
}

// ============ 生成题目 ============
const showGenerateModal = ref(false)
const genForm = reactive({ category: 'web', difficulty: 'medium', prompt: '' })
const genLoading = ref(false)
const genResult = ref(null)

function openGenerate() {
  genForm.category = 'web'
  genForm.difficulty = 'medium'
  genForm.prompt = ''
  genResult.value = null
  showGenerateModal.value = true
  document.body.style.overflow = 'hidden'
}

function closeGenerate() {
  showGenerateModal.value = false
  document.body.style.overflow = ''
}

async function submitGenerate() {
  genLoading.value = true
  genResult.value = null
  try {
    const data = await generateQuestion({
      category: genForm.category,
      difficulty: genForm.difficulty,
      prompt: genForm.prompt.trim()
    })
    genResult.value = { ok: true, title: data && data.title }
    notify.success('生成成功', `已生成题目「${data && data.title}」并自动部署`)
    await loadQuestions()
    setTimeout(closeGenerate, 1200)
  } catch {
    genResult.value = { ok: false }
  } finally {
    genLoading.value = false
  }
}

// ============ 生命周期 ============
onMounted(() => {
  loadQuestions()
  if (route.query.generate === '1') openGenerate()
})
watch(
  () => route.query.generate,
  (v) => {
    if (v === '1') openGenerate()
  }
)
onBeforeUnmount(stopPolling)
</script>

<template>
  <div>
    <AppNavbar />

    <section class="header-section">
      <div class="header-content">
        <h1 class="header-title">
          挑战题目
          <span class="challenge-count-tag">{{ loading ? '加载中...' : `共 ${challenges.length} 道题目` }}</span>
        </h1>
        <p class="header-subtitle">选择你喜欢的挑战类型，开始你的 CTF 之旅</p>

        <div class="filter-card">
          <div class="filter-grid">
            <div class="filter-group">
              <label class="filter-label">挑战类型</label>
              <select v-model="filters.type" class="filter-select">
                <option value="">全部类型</option>
                <option value="crypto">密码学</option>
                <option value="web">Web安全</option>
                <option value="reverse">逆向工程</option>
                <option value="misc">杂项</option>
              </select>
            </div>
            <div class="filter-group">
              <label class="filter-label">难度等级</label>
              <select v-model="filters.difficulty" class="filter-select">
                <option value="">全部难度</option>
                <option value="easy">简单</option>
                <option value="medium">中等</option>
                <option value="hard">困难</option>
                <option value="expert">专家</option>
              </select>
            </div>
            <div class="filter-group">
              <label class="filter-label">状态</label>
              <select v-model="filters.status" class="filter-select">
                <option value="">全部状态</option>
                <option value="unsolved">未解决</option>
                <option value="solved">已解决</option>
                <option value="attempted">尝试中</option>
              </select>
            </div>
            <div class="filter-group">
              <label class="filter-label">搜索</label>
              <input v-model="filters.search" type="text" placeholder="搜索题目..." class="search-input" />
            </div>
          </div>
        </div>
      </div>
    </section>

    <section class="challenges-section">
      <div class="challenges-container">
        <div v-if="loading" class="empty">加载题目中...</div>
        <div v-else-if="filteredChallenges.length === 0" class="empty">暂无题目</div>
        <div v-else class="challenge-grid">
          <div
            v-for="c in filteredChallenges"
            :key="c.id"
            class="challenge-card"
            :class="{ completed: c.solved }"
            @click="openModal(c.id)"
          >
            <div class="challenge-header">
              <span class="challenge-type-badge" :class="c.type">{{ typeNames[c.type] || '未知' }}</span>
              <span class="challenge-points">{{ c.points }}分</span>
            </div>
            <h3 class="challenge-title">{{ c.title }}</h3>
            <p class="challenge-description">{{ c.description }}</p>
            <div class="challenge-footer">
              <span class="difficulty-badge" :class="c.difficulty">{{ diffNames[c.difficulty] || '未知' }}</span>
              <div class="challenge-meta">
                <span><i class="fas fa-user"></i> {{ c.solveCount }}</span>
              </div>
            </div>
          </div>
        </div>
      </div>
    </section>

    <AppFooter />

    <!-- 详情弹窗 -->
    <div v-if="showModal" class="modal-overlay" @click.self="closeModal">
      <div class="modal-content">
        <div class="modal-header">
          <h2 class="modal-title">{{ currentChallenge.title }}</h2>
          <button class="modal-close" @click="closeModal"><i class="fas fa-times"></i></button>
        </div>
        <div class="modal-body">
          <p class="modal-desc">{{ currentChallenge.description }}</p>

          <div class="meta-row">
            <span class="challenge-type-badge" :class="currentChallenge.type">{{ typeNames[currentChallenge.type] }}</span>
            <span class="difficulty-badge" :class="currentChallenge.difficulty">{{ diffNames[currentChallenge.difficulty] }}</span>
            <span class="challenge-points">{{ currentChallenge.points }}分</span>
            <a
              v-if="currentChallenge._fromBackend && currentChallenge.status === 'deployed'"
              :href="`http://localhost:${currentChallenge.containerPort || 80}`"
              target="_blank"
              class="visit-link"
            >
              <i class="fas fa-external-link-alt"></i> 访问靶场
            </a>
          </div>

          <div class="panel">
            <h4 class="panel-title">提示</h4>
            <div v-if="currentChallenge.hints.length">
              <div v-for="(h, i) in currentChallenge.hints" :key="i" class="hint-item">{{ h }}</div>
            </div>
            <div v-else class="muted">无提示</div>
          </div>

          <div v-if="currentChallenge.objectives.length" class="panel">
            <h4 class="panel-title">学习目标</h4>
            <div v-for="(o, i) in currentChallenge.objectives" :key="i" class="hint-item">
              <i class="fas fa-bullseye" style="color: var(--accent-blue); margin-right: 8px"></i>{{ o }}
            </div>
          </div>

          <div v-if="currentChallenge.steps.length" class="panel">
            <h4 class="panel-title">解题步骤</h4>
            <ol class="step-list">
              <li v-for="(s, i) in currentChallenge.steps" :key="i">{{ s }}</li>
            </ol>
          </div>

          <div v-if="currentChallenge.learning" class="panel">
            <h4 class="panel-title">学习总结</h4>
            <div class="learning-attack">{{ currentChallenge.learning.attack || '未知手法' }}</div>
            <p v-if="currentChallenge.learning.explanation" class="learning-explanation">{{ currentChallenge.learning.explanation }}</p>
            <div v-if="currentChallenge.learning.mitigation && currentChallenge.learning.mitigation.length" class="learning-block">
              <div class="learning-label">防御措施</div>
              <div v-for="(m, i) in currentChallenge.learning.mitigation" :key="i" class="hint-item">{{ m }}</div>
            </div>
            <div v-if="currentChallenge.learning.mitre && currentChallenge.learning.mitre.length" class="learning-block">
              <div class="learning-label">MITRE ATT&CK</div>
              <div class="mitre-row">
                <span v-for="(m, i) in currentChallenge.learning.mitre" :key="i" class="mitre-badge">{{ m }}</span>
              </div>
            </div>
          </div>

          <div class="panel">
            <h4 class="panel-title">靶场部署</h4>
            <div class="deploy-status" :style="{ background: statusMap[currentChallenge.status]?.bg }">
              <i class="fas" :class="statusMap[currentChallenge.status]?.icon" :style="{ color: statusMap[currentChallenge.status]?.color }"></i>
              <span :style="{ fontWeight: 600, color: statusMap[currentChallenge.status]?.color }">
                {{ statusMap[currentChallenge.status]?.text || '未部署' }}
              </span>
            </div>
            <div class="deploy-actions">
              <button
                v-if="currentChallenge.status !== 'deployed'"
                class="submit-button"
                :disabled="deploying || currentChallenge.status === 'deploying'"
                @click="deploy"
              >
                <i :class="deploying || currentChallenge.status === 'deploying' ? 'fas fa-spinner fa-spin' : 'fas fa-rocket'"></i>
                部署靶场
              </button>
              <button v-else class="stop-button" @click="stop">
                <i class="fas fa-stop"></i> 停止
              </button>
            </div>
          </div>

          <div class="panel">
            <h4 class="panel-title">提交 Flag</h4>
            <div class="flag-row">
              <input v-model="flagInput" type="text" placeholder="请输入 Flag" class="flag-input" @keyup.enter="submitFlag" />
              <button class="submit-button" :disabled="submitting" @click="submitFlag">
                <i v-if="submitting" class="fas fa-spinner fa-spin"></i>
                提交
              </button>
            </div>
          </div>

          <div class="panel">
            <h4 class="panel-title">AI 助手</h4>
            <div class="ai-row">
              <input v-model="aiInput" type="text" placeholder="向 AI 提问解题思路..." class="flag-input" @keyup.enter="askAI" />
              <button class="submit-button" :disabled="aiLoading" @click="askAI">
                <i v-if="aiLoading" class="fas fa-spinner fa-spin"></i>
                提问
              </button>
            </div>
            <div v-if="aiLoading" class="ai-loading"><i class="fas fa-spinner fa-spin"></i> AI 正在思考...</div>
            <div v-else-if="aiResponse" class="ai-response">{{ aiResponse }}</div>
          </div>
        </div>
      </div>
    </div>

    <!-- 生成题目弹窗 -->
    <div v-if="showGenerateModal" class="modal-overlay" @click.self="closeGenerate">
      <div class="modal-content">
        <div class="modal-header">
          <h2 class="modal-title">AI 生成题目</h2>
          <button class="modal-close" @click="closeGenerate"><i class="fas fa-times"></i></button>
        </div>
        <div class="modal-body">
          <div class="field">
            <label>类别</label>
            <select v-model="genForm.category" class="filter-select">
              <option value="web">Web安全</option>
              <option value="crypto">密码学</option>
              <option value="reverse">逆向工程</option>
              <option value="misc">杂项</option>
            </select>
          </div>
          <div class="field">
            <label>难度</label>
            <select v-model="genForm.difficulty" class="filter-select">
              <option value="easy">简单</option>
              <option value="medium">中等</option>
              <option value="hard">困难</option>
              <option value="expert">专家</option>
            </select>
          </div>
          <div class="field">
            <label>补充需求（可选）</label>
            <textarea v-model="genForm.prompt" rows="3" placeholder="例如：SQL 注入相关，带详细 writeup"></textarea>
          </div>

          <div v-if="genResult && genResult.ok" class="gen-result gen-ok">
            <i class="fas fa-check-circle"></i> 题目已生成并部署：{{ genResult.title }}
          </div>
          <div v-else-if="genResult && !genResult.ok" class="gen-result gen-fail">
            <i class="fas fa-times-circle"></i> 生成失败，请检查 AI API Key 配置
          </div>

          <button class="submit-button full" :disabled="genLoading" @click="submitGenerate">
            <i v-if="genLoading" class="fas fa-spinner fa-spin"></i>
            {{ genLoading ? 'AI 生成中...' : '生成题目' }}
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.header-section {
  background: linear-gradient(135deg, #f5f5f7 0%, #e8e8ed 100%);
  padding: 120px 0 80px;
  margin-top: 48px;
}

.header-content {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
  text-align: center;
}

.header-title {
  font-size: 48px;
  font-weight: 700;
  display: flex;
  align-items: center;
  gap: 16px;
  justify-content: center;
}

.challenge-count-tag {
  font-size: 16px;
  font-weight: 500;
  color: var(--accent-blue);
  background: rgba(0, 122, 255, 0.1);
  padding: 4px 12px;
  border-radius: 12px;
}

.header-subtitle {
  color: var(--secondary-text);
  margin-top: 12px;
  font-size: 18px;
}

.filter-card {
  max-width: 900px;
  margin: 40px auto 0;
  background: rgba(255, 255, 255, 0.8);
  backdrop-filter: blur(20px);
  border-radius: var(--radius-lg);
  padding: 24px;
  box-shadow: 0 8px 30px rgba(0, 0, 0, 0.06);
}

.filter-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 16px;
}

.filter-group {
  text-align: left;
}

.filter-label {
  display: block;
  font-size: 13px;
  font-weight: 500;
  color: var(--secondary-text);
  margin-bottom: 8px;
}

.filter-select,
.search-input {
  width: 100%;
  padding: 10px 12px;
  border: 1px solid var(--border-color);
  border-radius: var(--radius-sm);
  font-size: 14px;
  background: #fff;
  outline: none;
  transition: border-color 0.2s ease;
}

.filter-select:focus,
.search-input:focus {
  border-color: var(--accent-blue);
}

.challenges-section {
  padding: 60px 0 80px;
}

.challenges-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}

.challenge-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 24px;
}

.empty {
  text-align: center;
  color: var(--secondary-text);
  padding: 80px 0;
}

.challenge-card {
  background: var(--secondary-bg);
  border-radius: var(--radius-lg);
  padding: 32px;
  transition: all 0.3s ease;
  border: 1px solid rgba(0, 0, 0, 0.05);
  cursor: pointer;
  position: relative;
  overflow: hidden;
}

.challenge-card::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  height: 4px;
  background: linear-gradient(90deg, var(--accent-blue), var(--accent-green));
  opacity: 0;
  transition: opacity 0.3s ease;
}

.challenge-card:hover {
  transform: translateY(-8px);
  box-shadow: 0 20px 60px rgba(0, 0, 0, 0.1);
}

.challenge-card:hover::before {
  opacity: 1;
}

.challenge-card.completed {
  border-color: var(--accent-green);
}

.challenge-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 20px;
}

.challenge-type-badge {
  padding: 6px 12px;
  border-radius: 12px;
  font-size: 13px;
  font-weight: 600;
  text-transform: uppercase;
}

.challenge-type-badge.crypto { background: rgba(0, 122, 255, 0.1); color: var(--accent-blue); }
.challenge-type-badge.web { background: rgba(255, 149, 0, 0.1); color: var(--accent-orange); }
.challenge-type-badge.reverse { background: rgba(255, 59, 48, 0.1); color: var(--accent-red); }
.challenge-type-badge.misc { background: rgba(52, 199, 89, 0.1); color: var(--accent-green); }

.challenge-points {
  background: linear-gradient(135deg, var(--accent-blue), #0056cc);
  color: #fff;
  padding: 6px 12px;
  border-radius: 12px;
  font-size: 14px;
  font-weight: 600;
}

.challenge-title {
  font-size: 20px;
  font-weight: 600;
  margin-bottom: 12px;
  line-height: 1.3;
}

.challenge-description {
  font-size: 15px;
  color: var(--secondary-text);
  line-height: 1.6;
  margin-bottom: 24px;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.challenge-footer {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.challenge-meta {
  display: flex;
  gap: 12px;
  color: var(--secondary-text);
  font-size: 13px;
}

.difficulty-badge {
  padding: 4px 8px;
  border-radius: 8px;
  font-size: 12px;
  font-weight: 600;
}

.difficulty-badge.easy { background: rgba(52, 199, 89, 0.1); color: var(--accent-green); }
.difficulty-badge.medium { background: rgba(255, 149, 0, 0.1); color: var(--accent-orange); }
.difficulty-badge.hard { background: rgba(255, 59, 48, 0.1); color: var(--accent-red); }
.difficulty-badge.expert { background: rgba(124, 58, 237, 0.1); color: #7c3aed; }

/* 弹窗 */
.modal-overlay {
  position: fixed;
  inset: 0;
  background: rgba(0, 0, 0, 0.5);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 10000;
  padding: 20px;
}

.modal-content {
  background: #fff;
  border-radius: var(--radius-lg);
  max-width: 640px;
  width: 100%;
  max-height: 90vh;
  overflow-y: auto;
  box-shadow: 0 20px 60px rgba(0, 0, 0, 0.3);
}

.modal-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 24px 28px;
  border-bottom: 1px solid var(--border-color);
}

.modal-title {
  font-size: 22px;
  font-weight: 700;
}

.modal-close {
  font-size: 20px;
  color: var(--secondary-text);
  padding: 4px;
}

.modal-close:hover { color: var(--primary-text); }

.modal-body {
  padding: 28px;
}

.modal-desc {
  color: var(--primary-text);
  line-height: 1.7;
  margin-bottom: 24px;
}

.meta-row {
  display: flex;
  align-items: center;
  gap: 12px;
  flex-wrap: wrap;
  margin-bottom: 24px;
}

.visit-link {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 6px 12px;
  border-radius: 12px;
  background: var(--accent-green);
  color: #fff;
  font-size: 13px;
  font-weight: 600;
}

.panel {
  border: 1px solid var(--border-color);
  border-radius: var(--radius-md);
  padding: 20px;
  margin-bottom: 20px;
}

.panel-title {
  font-size: 16px;
  font-weight: 600;
  margin-bottom: 14px;
}

.hint-item {
  background: var(--secondary-bg);
  border-radius: var(--radius-sm);
  padding: 10px 14px;
  font-size: 14px;
  margin-bottom: 8px;
}

.step-list {
  margin: 0;
  padding-left: 22px;
  color: var(--primary-text);
  font-size: 14px;
  line-height: 1.7;
}

.step-list li {
  margin-bottom: 8px;
}

.learning-attack {
  display: inline-block;
  background: linear-gradient(135deg, var(--accent-red), #ff6b5e);
  color: #fff;
  padding: 6px 14px;
  border-radius: 12px;
  font-size: 14px;
  font-weight: 600;
  margin-bottom: 12px;
}

.learning-explanation {
  color: var(--primary-text);
  font-size: 14px;
  line-height: 1.7;
  margin-bottom: 14px;
}

.learning-block {
  margin-bottom: 14px;
}

.learning-block:last-child {
  margin-bottom: 0;
}

.learning-label {
  font-size: 13px;
  font-weight: 600;
  color: var(--secondary-text);
  margin-bottom: 8px;
}

.mitre-row {
  display: flex;
  gap: 8px;
  flex-wrap: wrap;
}

.mitre-badge {
  background: rgba(124, 58, 237, 0.1);
  color: #7c3aed;
  padding: 4px 10px;
  border-radius: 8px;
  font-size: 12px;
  font-weight: 600;
  font-family: monospace;
}

.muted { color: var(--secondary-text); font-size: 14px; }

.deploy-status {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 10px 14px;
  border-radius: var(--radius-sm);
  margin-bottom: 14px;
}

.deploy-actions { display: flex; gap: 12px; }

.submit-button {
  background: linear-gradient(135deg, var(--accent-blue), #0056cc);
  color: #fff;
  padding: 10px 20px;
  border-radius: var(--radius-sm);
  font-size: 14px;
  font-weight: 600;
  box-shadow: 0 2px 10px rgba(0, 122, 255, 0.3);
  transition: all 0.2s ease;
}

.submit-button:hover:not(:disabled) {
  transform: translateY(-1px);
}

.submit-button:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.stop-button {
  background: var(--accent-red);
  color: #fff;
  padding: 10px 20px;
  border-radius: var(--radius-sm);
  font-size: 14px;
  font-weight: 600;
}

.flag-row,
.ai-row {
  display: flex;
  gap: 12px;
}

.flag-input {
  flex: 1;
  padding: 10px 14px;
  border: 1px solid var(--border-color);
  border-radius: var(--radius-sm);
  font-size: 14px;
  outline: none;
}

.flag-input:focus { border-color: var(--accent-blue); }

.ai-loading {
  display: flex;
  align-items: center;
  gap: 8px;
  color: var(--secondary-text);
  font-size: 14px;
  margin-top: 14px;
}

.ai-response {
  background: var(--secondary-bg);
  border-radius: var(--radius-sm);
  padding: 14px;
  font-size: 14px;
  line-height: 1.7;
  margin-top: 14px;
  white-space: pre-wrap;
}

.field {
  margin-bottom: 18px;
}

.field label {
  display: block;
  font-size: 14px;
  font-weight: 500;
  margin-bottom: 8px;
}

.field textarea {
  width: 100%;
  padding: 12px 14px;
  border: 1px solid var(--border-color);
  border-radius: var(--radius-sm);
  font-size: 14px;
  outline: none;
  resize: vertical;
}

.field textarea:focus { border-color: var(--accent-blue); }

.gen-result {
  padding: 10px 14px;
  border-radius: var(--radius-sm);
  font-size: 14px;
  font-weight: 600;
  margin-bottom: 16px;
}

.gen-ok { background: #e8f8ee; color: var(--accent-green); }
.gen-fail { background: #fdeaea; color: var(--accent-red); }

.submit-button.full {
  width: 100%;
  padding: 14px;
  font-size: 16px;
}

@media (max-width: 1024px) {
  .challenge-grid { grid-template-columns: repeat(2, 1fr); }
  .filter-grid { grid-template-columns: repeat(2, 1fr); }
}

@media (max-width: 640px) {
  .challenge-grid { grid-template-columns: 1fr; }
  .header-title { font-size: 34px; }
}
</style>
