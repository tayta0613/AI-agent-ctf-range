import json

with open('challenges.json', 'r', encoding='utf-8') as f:
    data = json.load(f)

# 定义有真实靶场的题目端口映射
challenge_ports = {}

# Web安全题目 - SQL注入 (id 51-75 范围内找SQL注入的)
for i, c in enumerate(data['challenges']):
    title = c.get('title', '')
    desc = c.get('description', '')

    # SQL注入类题目 -> 端口8081
    if 'SQL注入' in title or 'sql' in title.lower():
        c['port'] = 8081
        c['target_url'] = 'http://localhost:8081'

    # XSS类题目 -> 端口8082
    elif 'XSS' in title or 'xss' in desc.lower():
        c['port'] = 8082
        c['target_url'] = 'http://localhost:8082'

    # 添加离线题目说明
    crypto_keywords = ['凯撒', 'Base64', '十六进制', 'URL编码', '摩斯', '密码']
    if c['type'] == 'crypto':
        if any(k in title for k in crypto_keywords) or any(k in desc for k in crypto_keywords):
            c['is_offline'] = True
            c['challenge_type'] = '离线题目 - 直接分析密文求解'

    # 逆向工程 -> 需要下载文件
    if c['type'] == 'reverse':
        c['challenge_type'] = '需要下载二进制文件进行分析'

    # 杂项 -> 部分需要文件
    if c['type'] == 'misc':
        if '隐写' in title or 'LSB' in title:
            c['challenge_type'] = '需要下载图片文件进行分析'

with open('challenges.json', 'w', encoding='utf-8') as f:
    json.dump(data, f, ensure_ascii=False, indent=2)

print('更新完成！')

# 统计
web_with_port = len([c for c in data['challenges'] if c.get('port')])
offline = len([c for c in data['challenges'] if c.get('is_offline')])
print(f'有靶场链接的题目: {web_with_port}')
print(f'离线题目: {offline}')
