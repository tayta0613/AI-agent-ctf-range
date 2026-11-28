<script setup>
// 页脚（已迁移为 Tailwind 工具类，主题色来自 tailwind.css 的 @theme）
const sections = [
  {
    title: '平台',
    links: [
      { href: '#/challenges', icon: 'fa-flag', label: '挑战赛' },
      { href: '#/challenges', icon: 'fa-book', label: '学习资源' },
      { href: '#/challenges', icon: 'fa-ranking-star', label: '排行榜' },
    ],
  },
  {
    title: '资源',
    links: [
      { href: '#/challenges', icon: 'fa-file-code', label: 'API 文档' },
      { href: '#/challenges', icon: 'fa-robot', label: 'AI 助手' },
      { href: '#/challenges', icon: 'fa-shield', label: '安全规范' },
    ],
  },
  {
    title: '关于',
    links: [
      { href: '#/challenges', icon: 'fa-users', label: '团队介绍' },
      { href: '#/challenges', icon: 'fa-envelope', label: '联系我们' },
    ],
  },
]
</script>

<template>
  <footer class="bg-surface-2 border-t border-line pt-16 pb-8">
    <div class="max-w-[1200px] mx-auto px-5">
      <div class="grid grid-cols-1 gap-8 mb-12 md:grid-cols-[2fr_1fr_1fr_1fr] md:gap-12">
        <div class="flex flex-col gap-4">
          <a class="flex items-center gap-3 text-2xl font-bold text-ink" href="#/">
            <i
              class="fas fa-shield-halved bg-linear-to-r from-accent to-accent-green bg-clip-text text-transparent"
            ></i>
            AI Agent CTF
          </a>
          <p class="text-[15px] text-ink-secondary leading-relaxed">
            面向人工智能与网络安全的 CTF 实战训练平台，通过 AI 智能生成题目，提供沉浸式攻防学习体验。
          </p>
        </div>

        <div v-for="s in sections" :key="s.title">
          <h4 class="text-[17px] font-semibold mb-4">{{ s.title }}</h4>
          <ul class="flex flex-col gap-3">
            <li v-for="l in s.links" :key="l.label">
              <a
                class="text-ink-secondary text-[15px] flex items-center gap-2 transition-colors duration-200 hover:text-accent"
                :href="l.href"
              >
                <i class="fas" :class="l.icon"></i>
                {{ l.label }}
              </a>
            </li>
          </ul>
        </div>
      </div>

      <div class="text-center pt-8 border-t border-line text-sm text-ink-secondary">
        © 2026 AI Agent CTF 平台 · 仅供学习交流使用
      </div>
    </div>
  </footer>
</template>
