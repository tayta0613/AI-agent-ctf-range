# -*- coding: utf-8 -*-
"""
生成「手工开发代码」：
  1. 独立目录 手工开发代码/ —— 按模块复制全部手写源码
  2. 清单文档 docs/手工开发代码清单.md —— 按模块列文件 + 行数统计
用法：python gen_manual_code.py
"""
import os
import shutil

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))  # 项目根
OUT_DIR = os.path.join(ROOT, '手工开发代码')
LIST_MD = os.path.join(ROOT, 'docs', '手工开发代码清单.md')

# 模块定义：name, desc, 展示/复制时去掉的前缀, [(根目录, 扩展名集合, 排除子串)]
MODULES = [
    ('01-后端-SpringBoot',
     '后端服务（Spring Boot + MyBatis-Plus，69 个 Java 类）',
     'src/main/',
     [
         ('src/main/java', {'.java'}, []),
         ('src/main/resources', {'.xml', '.properties', '.sql', '.txt', '.yml', '.php', '.md'},
          ['/static/assets/', 'static/index.html', 'static/manifest.json',
           'static/favicon.ico', '/generated/']),
     ]),
    ('02-前端-Vue3',
     '前端单页应用（Vue 3 + Vite + Pinia + Router）',
     'frontend/',
     [
         ('frontend/src', {'.vue', '.js', '.css'}, []),
         ('frontend', {'.html', '.json', '.js'}, ['/src/', '/node_modules/', 'package-lock.json']),
     ]),
    ('03-前端-React-HorizonUI改编',
     '前端管理后台（基于 GitHub 开源 Horizon UI 模板改编）',
     'frontend-react/',
     [
         ('frontend-react/src', {'.js', '.jsx', '.css'}, []),
         ('frontend-react', {'.html', '.json', '.js'},
          ['/src/', '/node_modules/', 'package-lock.json']),
     ]),
    ('04-前端-静态HTML-Apple风格',
     '前端原型（纯 HTML/CSS/JS，Apple 风格设计）',
     'AI Agent CTF交互平台/',
     [
         ('AI Agent CTF交互平台', {'.html', '.js', '.css', '.md'},
          ['/data/', '/resources/', '.vscode']),
         ('AI Agent CTF交互平台/data', {'.py'}, []),
     ]),
]


def count_nonempty(path):
    try:
        with open(path, 'r', encoding='utf-8', errors='ignore') as f:
            return sum(1 for ln in f if ln.strip())
    except Exception:
        return 0


def collect():
    """返回 [(name, desc, strip, [(rel_display, abs_path)])]"""
    result = []
    for name, desc, strip, specs in MODULES:
        pairs = []
        for rel_root, exts, excludes in specs:
            root = os.path.join(ROOT, rel_root.replace('/', os.sep))
            if not os.path.isdir(root):
                continue
            for dirpath, dirnames, filenames in os.walk(root):
                dirnames[:] = [d for d in dirnames if d not in ('node_modules', 'target', '.git', '.vscode', '.idea', 'public')]
                for fn in filenames:
                    ext = os.path.splitext(fn)[1].lower()
                    if ext not in exts:
                        continue
                    abs_path = os.path.join(dirpath, fn)
                    rel = os.path.relpath(abs_path, ROOT).replace('\\', '/')
                    if any(x in ('/' + rel) or x in rel for x in excludes):
                        continue
                    if not rel.startswith(strip):
                        continue
                    rel_display = rel[len(strip):]
                    pairs.append((rel_display, abs_path))
        pairs.sort(key=lambda p: p[0])
        result.append((name, desc, strip, pairs))
    return result


def copy_to_outdir(collected):
    if os.path.isdir(OUT_DIR):
        shutil.rmtree(OUT_DIR)
    os.makedirs(OUT_DIR)
    for name, desc, strip, pairs in collected:
        for rel_display, abs_path in pairs:
            dst = os.path.join(OUT_DIR, name, *rel_display.split('/'))
            os.makedirs(os.path.dirname(dst), exist_ok=True)
            shutil.copy2(abs_path, dst)


def build_list_md(collected):
    total_files = sum(len(p) for _, _, _, p in collected)
    total_lines = sum(count_nonempty(a) for _, _, _, p in collected for _, a in p)

    L = []
    L.append('# AI Agent CTF 交互平台 · 手工开发代码清单')
    L.append('')
    L.append('**软件名称**：AI Agent CTF 交互平台 　**版本**：V1.0')
    L.append('')
    L.append('**编制日期**：2026-09-18')
    L.append('')
    L.append('---')
    L.append('')
    L.append('## 一、总览')
    L.append('')
    L.append('本项目全部源码均为手工开发。其中「前端 React 管理后台」模块基于')
    L.append('GitHub 开源模板 [Horizon UI](https://github.com/horizon-ui/horizon-ui-chakra)')
    L.append('（MIT 协议）二次改编，属于本人在开源基础上的手工开发成果。')
    L.append('')
    L.append('| 模块 | 说明 | 文件数 | 有效代码行数 |')
    L.append('|------|------|--------|--------------|')
    for name, desc, strip, pairs in collected:
        lines = sum(count_nonempty(a) for _, a in pairs)
        L.append('| %s | %s | %d | %d |' % (name, desc, len(pairs), lines))
    L.append('| **合计** | 全部手写源码 | **%d** | **%d** |' % (total_files, total_lines))
    L.append('')
    L.append('> 说明：代码行数为去空行后的有效行数，未包含 `node_modules`、`target`、')
    L.append('> 编译产物与自动生成代码（MyBatis Generator 生成的 Mapper 除外）。')
    L.append('')
    L.append('---')
    L.append('')

    for name, desc, strip, pairs in collected:
        lines = sum(count_nonempty(a) for _, a in pairs)
        L.append('## %s' % name)
        L.append('')
        L.append('**模块说明**：%s' % desc)
        L.append('')
        L.append('**文件数**：%d　**有效代码行数**：%d' % (len(pairs), lines))
        L.append('')
        L.append('| 序号 | 文件路径 | 行数 |')
        L.append('|------|----------|------|')
        for idx, (rel_display, abs_path) in enumerate(pairs, 1):
            n = count_nonempty(abs_path)
            L.append('| %d | `%s` | %d |' % (idx, rel_display, n))
        L.append('')
        L.append('---')
        L.append('')

    L.append('')
    L.append('*本清单由脚本自动生成，与「手工开发代码」独立目录一一对应。*')
    return '\n'.join(L)


def main():
    collected = collect()
    copy_to_outdir(collected)
    md = build_list_md(collected)
    with open(LIST_MD, 'w', encoding='utf-8') as f:
        f.write(md)

    total_files = sum(len(p) for _, _, _, p in collected)
    total_lines = sum(count_nonempty(a) for _, _, _, p in collected for _, a in p)
    print('独立目录:', OUT_DIR)
    print('清单文档:', LIST_MD)
    print('模块数: %d  文件总数: %d  有效行数: %d' % (len(collected), total_files, total_lines))
    for name, desc, strip, pairs in collected:
        lines = sum(count_nonempty(a) for _, a in pairs)
        print('  %-34s 文件 %3d  行 %5d' % (name, len(pairs), lines))


if __name__ == '__main__':
    main()
