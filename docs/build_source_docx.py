# -*- coding: utf-8 -*-
"""
生成《源程序鉴别材料》Word 文档（图 + 码 对照版）：
  - 封面
  - 按功能模块组织：每个模块 = 界面截图（图）+ 对应功能的源代码（码）
  - 有头有尾：开头 = 系统启动 + 用户登录；结尾 = 退出登录（完整功能模块结束）
  - 代码带中文注释，反映软件系统实现的功能
  - 页眉：软件名称 + 版本号；页脚：第 X 页 共 Y 页
用法：python build_source_docx.py
"""
import os

from docx import Document
from docx.shared import Pt, Mm
from docx.enum.text import WD_ALIGN_PARAGRAPH
from docx.enum.section import WD_SECTION_START
from docx.oxml.ns import qn
from docx.oxml import OxmlElement

BASE = os.path.dirname(os.path.abspath(__file__))
ROOT = os.path.dirname(BASE)
SOFT_NAME = 'AI Agent CTF 交互平台'
VERSION = 'V1.0'
OUT_DOCX = os.path.join(BASE, '源程序鉴别材料.docx')
SHOT_DIR = os.path.join(BASE, 'screenshots')

# 代码段： (相对根目录路径, 起始标记/None=全文, 结束标记/None=到文件尾, 功能中文说明)
# 起始标记为「包含」行，结束标记为「不含」行（该行之前的代码被纳入）。
MODULES = [
    {
        'title': '一、系统启动与用户登录',
        'desc': '本模块是系统的入口：先启动 Spring Boot 后端服务，再由用户通过登录界面输入账号密码完成身份认证，进入挑战中心。',
        'shot': '02-login.png',
        'caption': '图 1　用户登录界面',
        'segs': [
            ('src/main/java/com/gec/ai_agent_ctf/AiAgentCtfApplication.java', None, None, '系统启动入口（Spring Boot 主类）'),
            ('AI Agent CTF交互平台/auth.js', None, None, '登录态管理（JWT 身份认证封装）'),
            ('AI Agent CTF交互平台/login.html', '<div id="loginPanel"', '<div id="registerPanel"', '登录表单（用户名/密码输入）'),
            ('AI Agent CTF交互平台/login.html', 'function handleLogin(event)', 'function handleRegister(event)', '登录提交与跳转逻辑'),
            ('src/main/java/com/gec/ai_agent_ctf/controller/UserController.java', '// ==================== 登录 ====================', '// ==================== 当前用户信息', '登录接口 /api/user/login（后端认证）'),
            ('src/main/java/com/gec/ai_agent_ctf/util/JwtUtil.java', None, None, 'JWT 令牌生成与解析'),
            ('src/main/java/com/gec/ai_agent_ctf/interceptor/JwtAuthInterceptor.java', None, None, '登录鉴权拦截器'),
            ('src/main/java/com/gec/ai_agent_ctf/entity/User.java', None, None, '用户实体（账号/密码/角色等字段）'),
            ('src/main/java/com/gec/ai_agent_ctf/mapper/UserMapper.java', None, None, '用户数据访问接口'),
            ('src/main/java/com/gec/ai_agent_ctf/dto/LoginResponse.java', None, None, '登录响应数据结构'),
            ('src/main/java/com/gec/ai_agent_ctf/annotation/AuthIgnore.java', None, None, '免登录注解'),
            ('src/main/java/com/gec/ai_agent_ctf/config/AuthConfig.java', None, None, '登录鉴权拦截器配置'),
            ('src/main/java/com/gec/ai_agent_ctf/config/CorsConfig.java', None, None, '跨域访问配置'),
        ],
    },
    {
        'title': '二、用户注册',
        'desc': '新用户通过注册界面填写用户名、邮箱、密码创建账号，前端做格式校验，后端使用 BCrypt 加密存储密码。',
        'shot': '03-register.png',
        'caption': '图 2　用户注册界面',
        'segs': [
            ('AI Agent CTF交互平台/login.html', '<div id="registerPanel"', '<div id="notification"', '注册表单（用户名/邮箱/密码）'),
            ('AI Agent CTF交互平台/login.html', 'function handleRegister(event)', 'anime({', '注册提交、前端校验与跳转逻辑'),
            ('src/main/java/com/gec/ai_agent_ctf/controller/UserController.java', '// ==================== 注册 ====================', '// ==================== 登录 ====================', '注册接口 /api/user/register（密码加密存储）'),
        ],
    },
    {
        'title': '三、平台首页',
        'desc': '首页展示平台核心能力与数据看板，引导用户进入挑战中心或查看 API 演示。',
        'shot': '01-index.png',
        'caption': '图 3　平台首页',
        'segs': [
            ('AI Agent CTF交互平台/index.html', '<section class="hero-section"', '<section class="feature-section"', '首页首屏（平台介绍与数据统计）'),
        ],
    },
    {
        'title': '四、挑战题目列表',
        'desc': '从后端加载 CTF 题目并以卡片形式展示，支持按类别、难度筛选与分页。',
        'shot': '04-challenges.png',
        'caption': '图 4　挑战题目列表界面',
        'segs': [
            ('AI Agent CTF交互平台/challenges.html', 'function initializeChallengesPage()', 'function mapQuestionToChallenge(q)', '页面初始化与后端题目加载'),
            ('AI Agent CTF交互平台/challenges.html', 'function mapQuestionToChallenge(q)', 'function updateTotalCount()', '后端数据到前端卡片结构的映射'),
            ('AI Agent CTF交互平台/challenges.html', 'function renderChallenges()', 'function getTypeName(type)', '题目卡片列表渲染'),
            ('src/main/java/com/gec/ai_agent_ctf/controller/CtfController.java', None, None, '题目列表/详情/生成/部署接口'),
            ('src/main/java/com/gec/ai_agent_ctf/entity/Challenge.java', None, None, '挑战题目实体'),
            ('src/main/java/com/gec/ai_agent_ctf/entity/CtfQuestion.java', None, None, 'CTF 题目实体（描述/FLAG/提示等字段）'),
            ('src/main/java/com/gec/ai_agent_ctf/mapper/ChallengeMapper.java', None, None, '挑战题目数据访问接口'),
            ('src/main/java/com/gec/ai_agent_ctf/mapper/CtfQuestionMapper.java', None, None, 'CTF 题目数据访问接口'),
        ],
    },
    {
        'title': '五、题目详情与 Flag 提交',
        'desc': '点击题目卡片弹出详情弹窗，展示题目描述、提示、部署状态，用户可提交 Flag 完成挑战。',
        'shot': '05-challenge-detail.png',
        'caption': '图 5　题目详情弹窗',
        'segs': [
            ('AI Agent CTF交互平台/challenges.html', 'function openChallengeModal(challengeId)', 'function closeChallengeModal()', '打开详情弹窗（渲染描述/提示/靶场状态）'),
            ('AI Agent CTF交互平台/challenges.html', 'function submitFlag()', 'function askAI()', 'Flag 提交与判题逻辑'),
            ('src/main/java/com/gec/ai_agent_ctf/entity/SubmitRecord.java', None, None, '答题提交记录实体'),
            ('src/main/java/com/gec/ai_agent_ctf/mapper/SubmitRecordMapper.java', None, None, '提交记录数据访问接口'),
        ],
    },
    {
        'title': '六、AI 生成题目与靶场部署',
        'desc': '调用大模型自动生成 CTF 题目（描述/FLAG/Dockerfile/解题思路），落库后触发 Docker 靶场自动部署。',
        'shot': '06-ai-generate.png',
        'caption': '图 6　AI 生成题目对话框',
        'segs': [
            ('AI Agent CTF交互平台/challenges.html', 'function generateNewChallenge()', 'function deployChallenge()', '生成题目对话框与提交逻辑'),
            ('AI Agent CTF交互平台/challenges.html', 'function deployChallenge()', 'function pollDeployStatus()', '触发靶场部署'),
            ('AI Agent CTF交互平台/challenges.html', 'function pollDeployStatus()', 'function stopChallenge()', '轮询靶场部署状态'),
            ('src/main/java/com/gec/ai_agent_ctf/service/CtfQuestionService.java', None, None, 'AI 出题服务（生成并解析题目、触发部署）'),
            ('src/main/java/com/gec/ai_agent_ctf/service/ZhipuAIService.java', None, None, '智谱清言 AI 接口服务'),
            ('src/main/java/com/gec/ai_agent_ctf/service/DockerDeployService.java', None, None, 'Docker 靶场部署服务（动态 Flag 注入）'),
            ('src/main/java/com/gec/ai_agent_ctf/dto/QuestionGenerateRequest.java', None, None, '题目生成请求参数'),
            ('src/main/java/com/gec/ai_agent_ctf/dto/QuestionGenerateResponse.java', None, None, '题目生成结果数据结构'),
        ],
    },
    {
        'title': '七、AI 助手问答',
        'desc': '题目详情弹窗内嵌 AI 助手，基于千问大模型为用户提供解题思路与提示。',
        'shot': '07-ai-assistant.png',
        'caption': '图 7　AI 助手问答界面',
        'segs': [
            ('AI Agent CTF交互平台/challenges.html', 'function askAI()', 'function downloadFile(filename)', 'AI 助手提问与响应逻辑'),
            ('src/main/java/com/gec/ai_agent_ctf/controller/QwenController.java', None, None, 'AI 助手问答接口 /api/qwen/chat'),
            ('src/main/java/com/gec/ai_agent_ctf/service/QwenAIService.java', None, None, '阿里云千问 AI 接口服务'),
            ('src/main/java/com/gec/ai_agent_ctf/config/QwenAIConfig.java', None, None, '千问 AI 参数配置'),
            ('src/main/java/com/gec/ai_agent_ctf/config/SiliconFlowAIConfig.java', None, None, '硅基流动 AI 参数配置'),
            ('src/main/java/com/gec/ai_agent_ctf/service/SiliconFlowAIService.java', None, None, '硅基流动 AI 接口服务'),
        ],
    },
    {
        'title': '八、管理后台',
        'desc': '管理员通过后台配置站点名称、API 服务、容器超时时间等系统参数。',
        'shot': '08-admin.png',
        'caption': '图 8　管理后台界面',
        'segs': [
            ('AI Agent CTF交互平台/admin.html', '<h3 class="card-title"><i class="fas fa-cog"></i> 系统设置</h3>', '<h3 class="card-title"><i class="fas fa-info-circle"></i> 配置说明</h3>', '系统设置表单'),
            ('src/main/java/com/gec/ai_agent_ctf/controller/AdminConfigController.java', None, None, '系统配置读取/保存接口'),
            ('src/main/java/com/gec/ai_agent_ctf/entity/SystemConfig.java', None, None, '系统配置实体'),
            ('src/main/java/com/gec/ai_agent_ctf/service/SystemConfigService.java', None, None, '系统配置服务接口'),
            ('src/main/java/com/gec/ai_agent_ctf/service/impl/SystemConfigServiceImpl.java', None, None, '系统配置服务实现'),
            ('src/main/java/com/gec/ai_agent_ctf/mapper/SystemConfigMapper.java', None, None, '系统配置数据访问接口'),
            ('src/main/java/com/gec/ai_agent_ctf/config/SwaggerConfig.java', None, None, '接口文档（Swagger）配置'),
        ],
    },
    {
        'title': '九、个人中心与学习统计',
        'desc': '展示用户的总分、答题数、正确率、分类得分等学习数据，并以图表形式可视化。',
        'shot': '09-profile.png',
        'caption': '图 9　个人中心（学习数据统计）',
        'segs': [
            ('AI Agent CTF交互平台/profile.html', 'function loadUserStats()', 'function loadMockStats()', '学习数据统计加载与渲染'),
            ('src/main/java/com/gec/ai_agent_ctf/controller/UserStatsController.java', None, None, '学习数据统计接口'),
            ('src/main/java/com/gec/ai_agent_ctf/entity/UserStats.java', None, None, '用户学习统计实体'),
            ('src/main/java/com/gec/ai_agent_ctf/entity/CategoryStats.java', None, None, '分类学习统计实体'),
            ('src/main/java/com/gec/ai_agent_ctf/service/UserStatsService.java', None, None, '学习统计服务接口'),
            ('src/main/java/com/gec/ai_agent_ctf/service/impl/UserStatsServiceImpl.java', None, None, '学习统计服务实现'),
        ],
    },
    {
        'title': '十、智能题目推荐',
        'desc': '基于用户相似度（协同过滤）算法，分析用户解题风格，为其推荐个性化题目与薄弱题型练习建议。',
        'shot': '10-recommend.png',
        'caption': '图 10　智能题目推荐（协同过滤）',
        'segs': [
            ('AI Agent CTF交互平台/profile.html', 'function loadRecommendations()', 'function normalizeCategory(c)', '「为你推荐」加载与渲染（协同过滤推荐）'),
            ('AI Agent CTF交互平台/profile.html', 'function renderRecommendList(data)', 'function getCategoryColor(category)', '「薄弱题型推荐」渲染'),
            ('src/main/java/com/gec/ai_agent_ctf/controller/RecommendController.java', None, None, '题目推荐接口（推荐/相似用户/能力画像）'),
            ('src/main/java/com/gec/ai_agent_ctf/service/QuestionRecommendService.java', None, None, '推荐服务接口定义'),
            ('src/main/java/com/gec/ai_agent_ctf/service/impl/QuestionRecommendServiceImpl.java', None, None, '推荐服务实现（特征向量/余弦相似度/协同过滤）'),
            ('src/main/java/com/gec/ai_agent_ctf/dto/RecommendationDTO.java', None, None, '推荐结果数据结构'),
            ('src/main/java/com/gec/ai_agent_ctf/dto/RecommendationRequest.java', None, None, '推荐请求参数'),
            ('src/main/java/com/gec/ai_agent_ctf/dto/UserSimilarityDTO.java', None, None, '用户相似度数据结构'),
        ],
    },
    {
        'title': '十一、退出登录（功能模块结束）',
        'desc': '用户退出登录时清除本地登录态并返回登录页，标志一个完整使用流程的结束。',
        'shot': None,
        'caption': None,
        'segs': [
            ('AI Agent CTF交互平台/auth.js', 'function logout(needConfirm)', 'return {', '退出登录（清除登录态并跳转）'),
        ],
    },
]


def set_run_font(run, ascii_font='Consolas', east_asia='宋体', size=None, bold=None, color=None):
    run.font.name = ascii_font
    r = run._element
    rPr = r.get_or_add_rPr()
    rFonts = rPr.find(qn('w:rFonts'))
    if rFonts is None:
        rFonts = rPr.makeelement(qn('w:rFonts'), {})
        rPr.append(rFonts)
    rFonts.set(qn('w:eastAsia'), east_asia)
    if size is not None:
        run.font.size = Pt(size)
    if bold is not None:
        run.bold = bold
    if color is not None:
        run.font.color.rgb = color


def add_page_field(paragraph, before='', after='', size=9):
    def add_text(txt):
        r = paragraph.add_run(txt)
        set_run_font(r, '宋体', '宋体', size)
    if before:
        add_text(before)
    run = paragraph.add_run()
    set_run_font(run, '宋体', '宋体', size)
    fld1 = OxmlElement('w:fldChar'); fld1.set(qn('w:fldCharType'), 'begin')
    instr = OxmlElement('w:instrText'); instr.set(qn('xml:space'), 'preserve'); instr.text = 'PAGE'
    fld2 = OxmlElement('w:fldChar'); fld2.set(qn('w:fldCharType'), 'end')
    run._r.append(fld1); run._r.append(instr); run._r.append(fld2)
    if after:
        add_text(after)


def add_numpages_field(paragraph, size=9):
    run = paragraph.add_run()
    set_run_font(run, '宋体', '宋体', size)
    fld1 = OxmlElement('w:fldChar'); fld1.set(qn('w:fldCharType'), 'begin')
    instr = OxmlElement('w:instrText'); instr.set(qn('xml:space'), 'preserve'); instr.text = 'NUMPAGES'
    fld2 = OxmlElement('w:fldChar'); fld2.set(qn('w:fldCharType'), 'end')
    run._r.append(fld1); run._r.append(instr); run._r.append(fld2)


def restart_page_number(section):
    sectPr = section._sectPr
    pgNumType = OxmlElement('w:pgNumType')
    pgNumType.set(qn('w:start'), '1')
    sectPr.append(pgNumType)


def resolve_segment(rel_path, start_marker, end_marker):
    """返回该代码段的文本行列表。start_marker=None 表示全文。"""
    abs_path = os.path.join(ROOT, rel_path.replace('/', os.sep))
    with open(abs_path, 'r', encoding='utf-8', errors='ignore') as f:
        lines = f.read().splitlines()
    if start_marker is None:
        return lines
    start_i = end_i = None
    for i, ln in enumerate(lines):
        if start_i is None and start_marker in ln:
            start_i = i
        if end_marker is not None and start_i is not None and end_marker in ln:
            end_i = i
            break
    if start_i is None:
        return []
    if end_i is None:
        return lines[start_i:]
    return lines[start_i:end_i]


def comment_prefix(rel_path):
    if rel_path.endswith('.html'):
        return '<!-- '
    return '// '


def comment_suffix(rel_path):
    if rel_path.endswith('.html'):
        return ' -->'
    return ''


def add_code_block(doc, rel_path, lines, comment):
    # 功能说明行（中文注释，置于代码块顶部）
    p = doc.add_paragraph()
    pf = p.paragraph_format
    pf.space_before = Pt(6); pf.space_after = Pt(2)
    r = p.add_run(comment_prefix(rel_path) + '===== ' + comment + ' =====' + comment_suffix(rel_path))
    set_run_font(r, 'Consolas', '宋体', 8.5, bold=True)
    # 代码正文
    for ln in lines:
        p = doc.add_paragraph()
        pf = p.paragraph_format
        pf.space_before = Pt(0); pf.space_after = Pt(0)
        pf.line_spacing = Pt(10.8)
        r = p.add_run(ln if ln else ' ')
        set_run_font(r, 'Consolas', '宋体', 8.5)


def build_cover(doc):
    p = doc.add_paragraph(); p.paragraph_format.space_before = Pt(180)
    p.alignment = WD_ALIGN_PARAGRAPH.CENTER
    r = p.add_run(SOFT_NAME)
    set_run_font(r, '宋体', '宋体', 26, bold=True)

    p = doc.add_paragraph(); p.alignment = WD_ALIGN_PARAGRAPH.CENTER
    r = p.add_run('源程序鉴别材料')
    set_run_font(r, '宋体', '宋体', 20, bold=True)

    p = doc.add_paragraph(); p.paragraph_format.space_before = Pt(60)
    p.alignment = WD_ALIGN_PARAGRAPH.CENTER
    r = p.add_run('（按功能模块组织，图码对照）')
    set_run_font(r, '宋体', '宋体', 12)

    p = doc.add_paragraph(); p.paragraph_format.space_before = Pt(40)
    p.alignment = WD_ALIGN_PARAGRAPH.CENTER
    for label, val in [('版　本　号：', VERSION), ('文档类型：', '源程序鉴别材料'),
                       ('编制日期：', '2026-09-21')]:
        p = doc.add_paragraph(); p.alignment = WD_ALIGN_PARAGRAPH.CENTER
        p.paragraph_format.space_after = Pt(6)
        r = p.add_run(label + val)
        set_run_font(r, '宋体', '宋体', 14)


def main():
    doc = Document()
    style = doc.styles['Normal']
    style.font.name = '宋体'
    style._element.rPr.rFonts.set(qn('w:eastAsia'), '宋体')
    style.font.size = Pt(9)

    # 第 1 节：封面
    sec1 = doc.sections[0]
    sec1.page_width = Mm(210); sec1.page_height = Mm(297)
    sec1.top_margin = Mm(25); sec1.bottom_margin = Mm(25)
    sec1.left_margin = Mm(25); sec1.right_margin = Mm(25)
    sec1.header.is_linked_to_previous = False
    sec1.footer.is_linked_to_previous = False
    build_cover(doc)

    # 第 2 节：正文
    sec2 = doc.add_section(WD_SECTION_START.NEW_PAGE)
    sec2.page_width = Mm(210); sec2.page_height = Mm(297)
    sec2.top_margin = Mm(20); sec2.bottom_margin = Mm(18)
    sec2.left_margin = Mm(18); sec2.right_margin = Mm(18)

    header = sec2.header
    header.is_linked_to_previous = False
    hp = header.paragraphs[0]
    hp.alignment = WD_ALIGN_PARAGRAPH.CENTER
    hr = hp.add_run(SOFT_NAME + '　' + VERSION)
    set_run_font(hr, '宋体', '宋体', 9, bold=True)

    footer = sec2.footer
    footer.is_linked_to_previous = False
    fp = footer.paragraphs[0]
    fp.alignment = WD_ALIGN_PARAGRAPH.CENTER
    fr = fp.add_run('第 ')
    set_run_font(fr, '宋体', '宋体', 9)
    add_page_field(fp, size=9)
    fr = fp.add_run(' 页　共 ')
    set_run_font(fr, '宋体', '宋体', 9)
    add_numpages_field(fp, size=9)
    fr = fp.add_run(' 页')
    set_run_font(fr, '宋体', '宋体', 9)

    restart_page_number(sec2)

    total_code_lines = 0
    for mod in MODULES:
        # 模块标题
        p = doc.add_paragraph()
        p.paragraph_format.space_before = Pt(12); p.paragraph_format.space_after = Pt(4)
        r = p.add_run(mod['title'])
        set_run_font(r, '宋体', '宋体', 14, bold=True)
        # 模块说明
        p = doc.add_paragraph()
        p.paragraph_format.space_after = Pt(6)
        r = p.add_run(mod['desc'])
        set_run_font(r, '宋体', '宋体', 10.5)
        # 截图
        if mod['shot']:
            shot_path = os.path.join(SHOT_DIR, mod['shot'])
            if os.path.exists(shot_path):
                pic_p = doc.add_paragraph()
                pic_p.alignment = WD_ALIGN_PARAGRAPH.CENTER
                pic_p.paragraph_format.space_before = Pt(4); pic_p.paragraph_format.space_after = Pt(2)
                run = pic_p.add_run()
                run.add_picture(shot_path, width=Mm(158))
                cap_p = doc.add_paragraph()
                cap_p.alignment = WD_ALIGN_PARAGRAPH.CENTER
                cap_p.paragraph_format.space_after = Pt(8)
                r = cap_p.add_run(mod['caption'])
                set_run_font(r, '宋体', '宋体', 9, bold=False)
        # 代码
        for rel_path, start_marker, end_marker, comment in mod['segs']:
            lines = resolve_segment(rel_path, start_marker, end_marker)
            total_code_lines += len(lines)
            add_code_block(doc, rel_path, lines, comment)

        # 模块之间分页（最后一个模块不额外分页）
        if mod is not MODULES[-1]:
            doc.add_page_break()

    doc.save(OUT_DOCX)
    print('已生成:', OUT_DOCX)
    print('代码总行数（含注释行）:', total_code_lines)


if __name__ == '__main__':
    main()
