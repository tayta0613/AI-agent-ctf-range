# -*- coding: utf-8 -*-
"""
将「操作说明书」Markdown 转为 Word(.docx)，并将 Mermaid 流程图替换为对应 PNG 图片。
用法：python to_docx_manual.py
"""
import os
import re

from docx import Document
from docx.shared import Pt, Mm
from docx.oxml.ns import qn

BASE = os.path.dirname(os.path.abspath(__file__))
SRC = os.path.join(BASE, 'software-operation-manual.md')
OUT = os.path.join(BASE, '软件操作说明书.docx')
DIAGRAM_DIR = os.path.join(BASE, 'diagrams')

# Mermaid 流程图按出现顺序映射到图片
DIAGRAMS = [
    'flow-1-overall.png',
    'flow-2-login.png',
    'flow-3-generate.png',
    'flow-4-deploy.png',
    'flow-5-submit.png',
    'flow-6-architecture.png',
]


def set_run_font(run, ascii_font='Consolas', east_asia='宋体', size=None, bold=None):
    run.font.name = ascii_font
    rPr = run._element.get_or_add_rPr()
    rFonts = rPr.find(qn('w:rFonts'))
    if rFonts is None:
        rFonts = rPr.makeelement(qn('w:rFonts'), {})
        rPr.append(rFonts)
    rFonts.set(qn('w:eastAsia'), east_asia)
    if size is not None:
        run.font.size = Pt(size)
    if bold is not None:
        run.bold = bold


def add_inline(paragraph, text, size=11):
    tokens = re.split(r'(\*\*.*?\*\*|`[^`]*`)', text)
    for tok in tokens:
        if not tok:
            continue
        if tok.startswith('**') and tok.endswith('**') and len(tok) > 4:
            run = paragraph.add_run(tok[2:-2])
            set_run_font(run, '宋体', '宋体', size, bold=True)
        elif tok.startswith('`') and tok.endswith('`') and len(tok) > 2:
            run = paragraph.add_run(tok[1:-1])
            set_run_font(run, 'Consolas', '宋体', size)
        else:
            run = paragraph.add_run(tok)
            set_run_font(run, '宋体', '宋体', size)


def convert():
    with open(SRC, 'r', encoding='utf-8') as f:
        lines = f.read().split('\n')

    doc = Document()
    section = doc.sections[0]
    section.page_width = Mm(210)
    section.page_height = Mm(297)
    section.top_margin = Mm(25)
    section.bottom_margin = Mm(25)
    section.left_margin = Mm(25)
    section.right_margin = Mm(25)

    style = doc.styles['Normal']
    style.font.name = '宋体'
    style._element.rPr.rFonts.set(qn('w:eastAsia'), '宋体')
    style.font.size = Pt(11)

    diagram_idx = 0
    i = 0
    n = len(lines)
    while i < n:
        line = lines[i]
        stripped = line.strip()

        # Mermaid 流程图块 → 嵌入对应图片
        if stripped.startswith('```mermaid'):
            i += 1
            while i < n and not lines[i].strip().startswith('```'):
                i += 1
            i += 1  # 跳过结尾 ```
            if diagram_idx < len(DIAGRAMS):
                img = os.path.join(DIAGRAM_DIR, DIAGRAMS[diagram_idx])
                if os.path.exists(img):
                    p = doc.add_paragraph()
                    p.alignment = 1  # 居中
                    run = p.add_run()
                    run.add_picture(img, width=Mm(150))
                diagram_idx += 1
            continue

        # 普通代码块（bash/properties 等）
        if stripped.startswith('```'):
            i += 1
            while i < n and not lines[i].strip().startswith('```'):
                p = doc.add_paragraph()
                pf = p.paragraph_format
                pf.space_before = Pt(0)
                pf.space_after = Pt(0)
                pf.line_spacing = Pt(13)
                r = p.add_run(lines[i] if lines[i].strip() else ' ')
                set_run_font(r, 'Consolas', '宋体', 9)
                i += 1
            i += 1
            continue

        # 分隔线
        if stripped == '---':
            i += 1
            continue

        # 表格
        if stripped.startswith('|') and i + 1 < n and re.match(r'^\s*\|[\s:\-|]+\|\s*$', lines[i + 1]):
            header = [c.strip() for c in stripped.strip('|').split('|')]
            i += 2
            rows = []
            while i < n and lines[i].strip().startswith('|'):
                rows.append([c.strip() for c in lines[i].strip().strip('|').split('|')])
                i += 1
            table = doc.add_table(rows=1, cols=len(header))
            table.style = 'Table Grid'
            hdr = table.rows[0].cells
            for j, h in enumerate(header):
                hdr[j].text = ''
                r = hdr[j].paragraphs[0].add_run(h)
                set_run_font(r, '宋体', '宋体', 10, bold=True)
            for row in rows:
                cells = table.add_row().cells
                for j, val in enumerate(row):
                    cells[j].text = ''
                    r = cells[j].paragraphs[0].add_run(val)
                    set_run_font(r, '宋体', '宋体', 10)
            doc.add_paragraph()
            continue

        # 标题
        m = re.match(r'^(#{1,3})\s+(.*)$', line)
        if m:
            level = len(m.group(1))
            p = doc.add_paragraph()
            p.paragraph_format.space_before = Pt(12 if level == 1 else 8)
            p.paragraph_format.space_after = Pt(6)
            r = p.add_run(m.group(2))
            if level == 1:
                set_run_font(r, '黑体', '黑体', 18, bold=True)
            elif level == 2:
                set_run_font(r, '黑体', '黑体', 14, bold=True)
            else:
                set_run_font(r, '黑体', '黑体', 12, bold=True)
            i += 1
            continue

        # 无序列表
        if re.match(r'^\s*-\s+', line):
            p = doc.add_paragraph(style='List Bullet')
            add_inline(p, re.sub(r'^\s*-\s+', '', line), 11)
            i += 1
            continue

        # 有序列表
        m = re.match(r'^\s*\d+[.)]\s+(.*)$', line)
        if m:
            p = doc.add_paragraph(style='List Number')
            add_inline(p, m.group(1), 11)
            i += 1
            continue

        # 空行
        if stripped == '':
            i += 1
            continue

        # 普通段落
        p = doc.add_paragraph()
        p.paragraph_format.space_after = Pt(4)
        add_inline(p, stripped, 11)
        i += 1

    doc.save(OUT)
    print('已生成:', OUT)
    print('嵌入流程图', diagram_idx, '张')


if __name__ == '__main__':
    convert()
