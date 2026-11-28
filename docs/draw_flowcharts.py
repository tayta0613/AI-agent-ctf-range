# -*- coding: utf-8 -*-
"""
用 matplotlib 绘制操作说明书中的流程图/逻辑图，输出 PNG。
"""
import os
import matplotlib
matplotlib.use('Agg')
import matplotlib.pyplot as plt
from matplotlib.patches import FancyBboxPatch, Polygon
from matplotlib.font_manager import FontProperties

BASE = os.path.dirname(os.path.abspath(__file__))
OUT = os.path.join(BASE, 'diagrams')
os.makedirs(OUT, exist_ok=True)

FONT = FontProperties(fname='C:/Windows/Fonts/msyh.ttc')
FONT_B = FontProperties(fname='C:/Windows/Fonts/msyhbd.ttc')

BOX_W, BOX_H = 2.5, 0.72
DIA_W, DIA_H = 2.0, 1.0
BLUE = '#3b82f6'
LIGHT = '#eef4ff'
GREEN = '#34c759'
ORANGE = '#ff9500'
GRAY = '#6e6e73'


def draw_node(ax, cx, cy, text, kind='box', w=BOX_W, h=BOX_H, fc=LIGHT, ec=BLUE):
    if kind == 'diamond':
        poly = Polygon([
            (cx, cy + h / 2), (cx + w / 2, cy), (cx, cy - h / 2), (cx - w / 2, cy)
        ], closed=True, facecolor=fc, edgecolor=ec, linewidth=1.4, zorder=2)
        ax.add_patch(poly)
    elif kind == 'start':
        box = FancyBboxPatch((cx - w / 2, cy - h / 2), w, h,
                             boxstyle='round,pad=0.02,rounding_size=0.25',
                             facecolor=fc, edgecolor=ec, linewidth=1.4, zorder=2)
        ax.add_patch(box)
    else:
        box = FancyBboxPatch((cx - w / 2, cy - h / 2), w, h,
                             boxstyle='round,pad=0.02,rounding_size=0.08',
                             facecolor=fc, edgecolor=ec, linewidth=1.4, zorder=2)
        ax.add_patch(box)
    ax.text(cx, cy, text, ha='center', va='center', fontproperties=FONT,
            fontsize=10, zorder=3)


def arrow(ax, p1, p2, label=None, color='#555'):
    ax.annotate('', xy=p2, xytext=p1,
                arrowprops=dict(arrowstyle='->', color=color, lw=1.4,
                                shrinkA=2, shrinkB=2), zorder=1)
    if label:
        mx, my = (p1[0] + p2[0]) / 2, (p1[1] + p2[1]) / 2
        dx, dy = p2[0] - p1[0], p2[1] - p1[1]
        ax.text(mx + 0.06 + (0.12 if dx > 0 else -0.12),
                my + (0.12 if dy > 0 else -0.12), label,
                ha='center', va='center', fontproperties=FONT, fontsize=9, color='#d33')


def new_ax(fig, xlim, ylim, title):
    ax = fig.add_axes([0, 0, 1, 1])
    ax.set_xlim(*xlim)
    ax.set_ylim(*ylim)
    ax.invert_yaxis()
    ax.axis('off')
    ax.set_title(title, fontproperties=FONT_B, fontsize=14, pad=10)
    return ax


# ============ 图 1：系统总体业务流程 ============
fig = plt.figure(figsize=(9, 11))
ax = new_ax(fig, (0, 12), (0, 18), '图 10-1  系统总体业务流程')

draw_node(ax, 6, 1, '用户访问系统', 'start', w=2.8)
draw_node(ax, 6, 2.6, '是否已登录？', 'diamond')
draw_node(ax, 2, 2.6, '注册 / 登录', 'start', w=2.6)
draw_node(ax, 2, 4.2, '签发 JWT 令牌')
draw_node(ax, 6, 4.2, '浏览挑战题目')
draw_node(ax, 10, 2.6, '已有令牌', 'start', w=2.4, fc='#f0fdf4', ec=GREEN)
draw_node(ax, 6, 5.8, '选择操作')
draw_node(ax, 2, 7.4, '题目详情')
draw_node(ax, 6, 7.4, 'AI 生成题目')
draw_node(ax, 10, 7.4, '个性化推荐')
draw_node(ax, 6, 9.0, '部署靶场')
draw_node(ax, 6, 10.6, '访问靶场解题')
draw_node(ax, 6, 12.2, '提交 Flag')
draw_node(ax, 6, 13.8, '判题：正确？', 'diamond')
draw_node(ax, 9, 13.8, '记录得分')
draw_node(ax, 9, 15.4, '数据统计', 'start', w=2.4)
draw_node(ax, 6, 15.4, '重新解题')

arrow(ax, (6, 1.36), (6, 2.15))
arrow(ax, (5.5, 2.6), (2.4, 2.6), '否')
arrow(ax, (6.5, 2.6), (9.8, 2.6), '是')
arrow(ax, (2, 3.1), (2, 3.85))
arrow(ax, (2, 4.55), (5.6, 4.55))
arrow(ax, (10, 3.1), (6.5, 4.0))
arrow(ax, (6, 4.55), (6, 5.45))
arrow(ax, (5, 5.8), (2, 7.05), '查看')
arrow(ax, (6, 6.15), (6, 7.05), '出题')
arrow(ax, (7, 5.8), (10, 7.05), '推荐')
arrow(ax, (2, 7.75), (5.6, 8.65))
arrow(ax, (10, 7.75), (6.4, 8.65))
arrow(ax, (6, 7.75), (6, 8.65))
arrow(ax, (6, 9.35), (6, 10.25))
arrow(ax, (6, 10.95), (6, 11.85))
arrow(ax, (6, 12.55), (6, 13.35))
arrow(ax, (6.5, 13.8), (9, 13.8), '是')
arrow(ax, (9, 14.15), (9, 15.05))
arrow(ax, (6, 14.25), (6, 15.05), '否')

fig.savefig(os.path.join(OUT, 'flow-1-overall.png'), dpi=150, bbox_inches='tight',
            facecolor='white')
plt.close(fig)

# ============ 图 2：用户登录逻辑图 ============
fig = plt.figure(figsize=(8, 9))
ax = new_ax(fig, (0, 10), (0, 15), '图 10-2  用户登录逻辑图')

draw_node(ax, 5, 1, '输入用户名/密码', 'start', w=3.0)
draw_node(ax, 5, 2.6, '参数非空校验', 'diamond')
draw_node(ax, 8, 2.6, '提示输入不能为空', fc='#fef2f2', ec='#ef4444')
draw_node(ax, 5, 4.2, '查询用户')
draw_node(ax, 5, 5.8, '用户是否存在？', 'diamond')
draw_node(ax, 8, 5.8, '提示用户名或密码错误', fc='#fef2f2', ec='#ef4444')
draw_node(ax, 5, 7.4, 'BCrypt 密码比对')
draw_node(ax, 5, 9.0, '密码是否匹配？', 'diamond')
draw_node(ax, 5, 10.6, '生成 JWT 令牌')
draw_node(ax, 5, 12.2, '返回令牌并跳转首页', 'start', w=3.4, fc='#f0fdf4', ec=GREEN)

arrow(ax, (5, 1.36), (5, 2.15))
arrow(ax, (5.5, 2.6), (8, 2.6), '不通过')
arrow(ax, (5, 3.05), (5, 3.85), '通过')
arrow(ax, (5, 4.55), (5, 5.35))
arrow(ax, (5.5, 5.8), (8, 5.8), '否')
arrow(ax, (5, 6.25), (5, 7.05), '是')
arrow(ax, (5, 7.75), (5, 8.55))
arrow(ax, (5.5, 9.0), (8, 5.8), '否')
arrow(ax, (5, 9.45), (5, 10.25), '是')
arrow(ax, (5, 10.95), (5, 11.85))

fig.savefig(os.path.join(OUT, 'flow-2-login.png'), dpi=150, bbox_inches='tight',
            facecolor='white')
plt.close(fig)

# ============ 图 3：AI 出题流程图 ============
fig = plt.figure(figsize=(8, 10))
ax = new_ax(fig, (0, 10), (0, 15), '图 10-3  AI 出题流程图')

draw_node(ax, 5, 1, '选择类别/难度/补充需求', 'start', w=3.6)
draw_node(ax, 5, 2.6, '拼接 Prompt 指令')
draw_node(ax, 5, 4.2, '调用 AI 服务生成题目')
draw_node(ax, 5, 5.8, '提取 JSON 文本')
draw_node(ax, 5, 7.4, 'Jackson 解析结构化字段')
draw_node(ax, 5, 9.0, '写入 ctf_question 表')
draw_node(ax, 5, 10.6, '自动部署靶场')
draw_node(ax, 5, 12.2, '部署成功？', 'diamond')
draw_node(ax, 8, 12.2, '状态=已部署', fc='#f0fdf4', ec=GREEN)
draw_node(ax, 2, 12.2, '状态=待部署', fc='#fef2f2', ec='#ef4444')
draw_node(ax, 5, 13.8, '返回生成结果', 'start', w=3.0)

for y in [1, 2.6, 4.2, 5.8, 7.4, 9.0, 10.6]:
    arrow(ax, (5, y + 0.36), (5, y + 1.24))
arrow(ax, (5.5, 12.2), (8, 12.2), '是')
arrow(ax, (4.5, 12.2), (2, 12.2), '否')
arrow(ax, (8, 12.55), (5.4, 13.45))
arrow(ax, (2, 12.55), (4.6, 13.45))

fig.savefig(os.path.join(OUT, 'flow-3-generate.png'), dpi=150, bbox_inches='tight',
            facecolor='white')
plt.close(fig)

# ============ 图 4：靶场部署流程图（动态 Flag） ============
fig = plt.figure(figsize=(8, 11))
ax = new_ax(fig, (0, 10), (0, 16), '图 10-4  靶场部署流程图（动态 Flag 注入）')

draw_node(ax, 5, 1, '接收部署请求', 'start', w=3.0)
draw_node(ax, 5, 2.6, '生成唯一动态 Flag')
draw_node(ax, 5, 4.2, '写出 Dockerfile / compose / flag.txt')
draw_node(ax, 5, 5.8, 'snakeyaml 解析 compose')
draw_node(ax, 5, 7.4, '生成 override 注入 FLAG 环境变量')
draw_node(ax, 5, 9.0, 'docker compose up -d')
draw_node(ax, 5, 10.6, '退出码 = 0？', 'diamond')
draw_node(ax, 8, 10.6, '状态=deployed', fc='#f0fdf4', ec=GREEN)
draw_node(ax, 2, 10.6, '状态=deploy_failed', fc='#fef2f2', ec='#ef4444')
draw_node(ax, 5, 12.2, '回写部署路径与状态')

for y in [1, 2.6, 4.2, 5.8, 7.4, 9.0]:
    arrow(ax, (5, y + 0.36), (5, y + 1.24))
arrow(ax, (5, 9.35), (5, 10.15))
arrow(ax, (5.5, 10.6), (8, 10.6), '是')
arrow(ax, (4.5, 10.6), (2, 10.6), '否')
arrow(ax, (8, 10.95), (5.4, 11.85))
arrow(ax, (2, 10.95), (4.6, 11.85))

fig.savefig(os.path.join(OUT, 'flow-4-deploy.png'), dpi=150, bbox_inches='tight',
            facecolor='white')
plt.close(fig)

# ============ 图 5：答题判题流程图 ============
fig = plt.figure(figsize=(8, 9))
ax = new_ax(fig, (0, 10), (0, 14), '图 10-5  答题判题流程图')

draw_node(ax, 5, 1, '用户提交 Flag', 'start', w=3.0)
draw_node(ax, 5, 2.6, '非空校验', 'diamond')
draw_node(ax, 8, 2.6, '提示请输入 Flag', fc='#fef2f2', ec='#ef4444')
draw_node(ax, 5, 4.2, '查询题目动态 Flag')
draw_node(ax, 5, 5.8, '答案是否匹配？', 'diamond')
draw_node(ax, 2, 5.8, '记录提交：正确', fc='#f0fdf4', ec=GREEN)
draw_node(ax, 8, 5.8, '记录提交：错误', fc='#fef2f2', ec='#ef4444')
draw_node(ax, 2, 7.4, '提示挑战完成')
draw_node(ax, 8, 7.4, '提示 Flag 不正确')
draw_node(ax, 5, 9.0, '写入 submit_record 表')

arrow(ax, (5, 1.36), (5, 2.15))
arrow(ax, (5.5, 2.6), (8, 2.6), '不通过')
arrow(ax, (5, 3.05), (5, 3.85), '通过')
arrow(ax, (5, 4.55), (5, 5.35))
arrow(ax, (4.5, 5.8), (2, 5.8), '是')
arrow(ax, (5.5, 5.8), (8, 5.8), '否')
arrow(ax, (2, 6.15), (2, 7.05))
arrow(ax, (8, 6.15), (8, 7.05))
arrow(ax, (2, 7.75), (4.8, 8.65))
arrow(ax, (8, 7.75), (5.2, 8.65))

fig.savefig(os.path.join(OUT, 'flow-5-submit.png'), dpi=150, bbox_inches='tight',
            facecolor='white')
plt.close(fig)

# ============ 图 6：系统总体架构图 ============
fig = plt.figure(figsize=(11, 7))
ax = new_ax(fig, (0, 14), (0, 9), '图 10-6  系统总体架构图')

# 三个分组框
def group(ax, x0, y0, w, h, title, color):
    ax.add_patch(FancyBboxPatch((x0, y0), w, h, boxstyle='round,pad=0.02',
                                facecolor='#fafafa', edgecolor=color, linewidth=1.5, zorder=0))
    ax.text(x0 + 0.2, y0 + 0.25, title, fontproperties=FONT_B, fontsize=11, color=color, zorder=1)

group(ax, 0.3, 0.3, 4.4, 7.8, '前端 Vue3 SPA', BLUE)
group(ax, 5.1, 0.3, 4.4, 7.8, '后端 Spring Boot', GREEN)
group(ax, 9.9, 0.3, 3.8, 7.8, '外部依赖', ORANGE)

front = [('登录页', 1.2), ('挑战列表页', 2.6), ('题目详情弹窗', 4.0), ('AI 出题弹窗', 5.4)]
back = [('Controller 层', 1.2), ('Service 业务层', 2.8), ('Mapper 持久层', 4.4),
        ('JWT 鉴权拦截器', 5.9), ('全局异常处理', 7.1)]
ext = [('MySQL 数据库', 1.2), ('Docker 靶场', 3.0), ('AI 出题 SiliconFlow', 4.8),
       ('AI 助手 千问', 6.6)]

for name, y in front:
    draw_node(ax, 2.5, y, name, w=2.2, h=0.6)
for name, y in back:
    draw_node(ax, 7.3, y, name, w=2.6, h=0.6)
for name, y in ext:
    draw_node(ax, 11.8, y, name, w=2.6, h=0.6, fc='#fff7ed', ec=ORANGE)

# 前端 → Controller
for y in [1.2, 2.6, 4.0, 5.4]:
    arrow(ax, (3.6, y), (6.0, 1.2))
# 后端内部
arrow(ax, (7.3, 1.5), (7.3, 2.5))
arrow(ax, (7.3, 3.1), (7.3, 4.1))
arrow(ax, (8.6, 1.2), (8.6, 5.6), None)
# 后端 → 外部
arrow(ax, (8.6, 1.2), (10.5, 1.2))
arrow(ax, (8.6, 2.8), (10.5, 3.0))
arrow(ax, (8.6, 2.8), (10.5, 4.8))
arrow(ax, (8.6, 2.8), (10.5, 6.6))
arrow(ax, (8.6, 4.4), (10.5, 1.2))

fig.savefig(os.path.join(OUT, 'flow-6-architecture.png'), dpi=150, bbox_inches='tight',
            facecolor='white')
plt.close(fig)

print('已生成', len(os.listdir(OUT)), '张流程图到', OUT)
for f in sorted(os.listdir(OUT)):
    print('  ', f, os.path.getsize(os.path.join(OUT, f)), 'bytes')
