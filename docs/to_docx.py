# -*- coding: utf-8 -*-
"""
将软著材料转换为 Word(.docx)：
  1. 源程序鉴别材料（source-program-material.txt）→ 每页 50 行、等宽字体、分页
  2. 软件设计说明书（software-design-specification.md）→ 标题/表格/列表/代码块
用法：python to_docx.py
"""
import os
import re

from docx import Document
from docx.shared import Pt, Mm, RGBColor
from docx.enum.text import WD_ALIGN_PARAGRAPH
from docx.oxml.ns import qn

BASE = os.path.dirname(os.path.abspath(__file__))
SOFT_NAME = 'AI Agent CTF 交互平台'
VERSION = 'V1.0'


def set_run_font(run, ascii_font='Consolas', east_asia='宋体', size=None, bold=None):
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


def add_inline(paragraph, text, size=11):
    """解析 **加粗** 与 `行内代码`，写入段落。"""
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


def convert_source_material():
    src = os.path.join(BASE, 'source-program-material.txt')
    out = os.path.join(BASE, '源程序鉴别材料.docx')

    with open(src, 'r', encoding='utf-8') as f:
        content = f.read()

    # 按页眉行切分每一页
    lines = content.split('\n')
    pages = []          # 每页为 (页眉文本, [50 行代码])
    current_header = None
    current_body = []
    for ln in lines:
        m = re.search(r'(第\s*\d+\s*页\s*共\s*\d+\s*页)', ln)
        if m and SOFT_NAME.split()[0] in ln:
            if current_header is not None:
                pages.append((current_header, current_body))
            current_header = ln
            current_body = []
        elif current_header is not None and ln.strip() and not ln.startswith('---'):
            current_body.append(ln)
    if current_header is not None:
        pages.append((current_header, current_body))

    doc = Document()
    section = doc.sections[0]
    section.page_width = Mm(210)
    section.page_height = Mm(297)
    section.top_margin = Mm(20)
    section.bottom_margin = Mm(18)
    section.left_margin = Mm(18)
    section.right_margin = Mm(18)

    for idx, (header, body) in enumerate(pages):
        # 页眉行
        p = doc.add_paragraph()
        p.paragraph_format.space_after = Pt(2)
        p.paragraph_format.space_before = Pt(0)
        r = p.add_run(header)
        set_run_font(r, '宋体', '宋体', 9, bold=True)
        # 分隔线
        p = doc.add_paragraph()
        p.paragraph_format.space_after = Pt(4)
        p.paragraph_format.space_before = Pt(0)
        r = p.add_run('-' * 70)
        set_run_font(r, 'Consolas', '宋体', 9)
        # 代码行（固定行高，保证每页 50 行）
        for line in body:
            p = doc.add_paragraph()
            pf = p.paragraph_format
            pf.space_before = Pt(0)
            pf.space_after = Pt(0)
            pf.line_spacing = Pt(10.8)
            r = p.add_run(line if line else ' ')
            set_run_font(r, 'Consolas', '宋体', 8.5)
        # 页间分页
        if idx != len(pages) - 1:
            doc.add_page_break()

    doc.save(out)
    print('已生成:', out, '（', len(pages), '页）')


def convert_spec():
    src = os.path.join(BASE, 'software-design-specification.md')
    out = os.path.join(BASE, '软件设计说明书.docx')

    with open(src, 'r', encoding='utf-8') as f:
        lines = f.read().split('\n')

    doc = Document()
    section = doc.sections[0]
    section.page_width = Mm(210)
    section.page_height = Mm(297)
    section.top_margin = Mm(25)
    section.bottom_margin = Mm(25)
    section.left_margin = Mm(25)
    section.right_margin = Mm(25)

    # 默认正文样式
    style = doc.styles['Normal']
    style.font.name = '宋体'
    style._element.rPr.rFonts.set(qn('w:eastAsia'), '宋体')
    style.font.size = Pt(11)

    i = 0
    n = len(lines)
    while i < n:
        line = lines[i]
        stripped = line.strip()

        # 代码块
        if stripped.startswith('```'):
            i += 1
            code_lines = []
            while i < n and not lines[i].strip().startswith('```'):
                code_lines.append(lines[i])
                i += 1
            i += 1  # 跳过结尾 ```
            for cl in code_lines:
                p = doc.add_paragraph()
                pf = p.paragraph_format
                pf.space_before = Pt(0)
                pf.space_after = Pt(0)
                pf.line_spacing = Pt(13)
                r = p.add_run(cl if cl else ' ')
                set_run_font(r, 'Consolas', '宋体', 9)
            i += 1 if i < n and lines[i].strip() == '' else 0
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
            hdr_cells = table.rows[0].cells
            for j, h in enumerate(header):
                hdr_cells[j].text = ''
                p = hdr_cells[j].paragraphs[0]
                r = p.add_run(h)
                set_run_font(r, '宋体', '宋体', 10, bold=True)
            for row in rows:
                cells = table.add_row().cells
                for j, val in enumerate(row):
                    cells[j].text = ''
                    p = cells[j].paragraphs[0]
                    r = p.add_run(val)
                    set_run_font(r, '宋体', '宋体', 10)
            doc.add_paragraph()
            continue

        # 标题
        m = re.match(r'^(#{1,3})\s+(.*)$', line)
        if m:
            level = len(m.group(1))
            text = m.group(2)
            p = doc.add_paragraph()
            p.paragraph_format.space_before = Pt(12 if level == 1 else 8)
            p.paragraph_format.space_after = Pt(6)
            r = p.add_run(text)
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
            text = re.sub(r'^\s*-\s+', '', line)
            p = doc.add_paragraph(style='List Bullet')
            add_inline(p, text, 11)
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

    doc.save(out)
    print('已生成:', out)


if __name__ == '__main__':
    convert_source_material()
    convert_spec()
