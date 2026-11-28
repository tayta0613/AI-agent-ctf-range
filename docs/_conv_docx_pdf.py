# -*- coding: utf-8 -*-
import subprocess, os, datetime

BASE = os.path.dirname(os.path.abspath(__file__))
docx = os.path.join(BASE, '源程序鉴别材料.docx')
pdf = os.path.join(BASE, '源程序鉴别材料.pdf')
log = os.path.join(BASE, '_conv_log.txt')

if os.path.exists(pdf):
    os.remove(pdf)
if os.path.exists(log):
    os.remove(log)

ps1 = (
    "$ErrorActionPreference = 'Stop'\n"
    "$out = @()\n"
    "try {\n"
    "  $word = New-Object -ComObject Word.Application\n"
    "  $word.Visible = $false\n"
    "  $word.DisplayAlerts = 0\n"
    "  $doc = $word.Documents.Open('%s')\n"
    "  $doc.Repaginate()\n"
    "  $doc.ExportAsFixedFormat('%s', 17)\n"
    "  $doc.Close($false)\n"
    "  $word.Quit()\n"
    "  $out += 'EXPORT_OK'\n"
    "} catch {\n"
    "  $out += ('EXPORT_ERR: ' + $_.Exception.Message)\n"
    "  if ($word) { $word.Quit() }\n"
    "}\n"
    "$out | Out-File -FilePath '%s' -Encoding utf8\n"
) % (docx, pdf, log)

ps1_path = os.path.join(BASE, '_conv.ps1')
# 关键：Windows PowerShell 5.1 只认 UTF-8 BOM，否则中文路径被当 GBK 读成乱码
with open(ps1_path, 'w', encoding='utf-8-sig') as f:
    f.write(ps1)

subprocess.run(['powershell', '-NoProfile', '-ExecutionPolicy', 'Bypass',
                '-File', ps1_path], capture_output=True, timeout=180)
os.remove(ps1_path)

print('PDF exists:', os.path.exists(pdf))
if os.path.exists(pdf):
    print('PDF size KB: %.1f' % (os.path.getsize(pdf) / 1024))
    print('PDF mtime:', datetime.datetime.fromtimestamp(os.path.getmtime(pdf)).strftime('%H:%M:%S'))
