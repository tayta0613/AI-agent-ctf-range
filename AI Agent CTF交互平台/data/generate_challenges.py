import json
import random

# 密码学题目模板
crypto_templates = {
    "easy": [
        {"title": "凯撒密码-偏移{offset}", "desc": "密文：{cipher}，偏移量为{offset}位，请解密", "flag": "CTF{{{answer}}}", "hints": ["凯撒密码是简单替换", "字母向后偏移固定位数", "flag格式CTF{{答案}}"]},
        {"title": "Base64解码{idx}", "desc": "解码以下Base64字符串：{b64}", "flag": "CTF{{{answer}}}", "hints": ["Base64是常见编码", "使用任何解码工具", "结果是flag格式"]},
        {"title": "十六进制转换{idx}", "desc": "将十六进制转换为ASCII：{hex_str}", "flag": "CTF{{{answer}}}", "hints": ["每两个十六进制字符代表一个ASCII", "0x41 = 'A'", "flag格式CTF{{答案}}"]},
        {"title": "URL编码解码{idx}", "desc": "解码：{url}", "flag": "CTF{{{answer}}}", "hints": ["URL编码使用%表示", "解码后是flag", "注意大小写"]},
        {"title": "摩斯电码{idx}", "desc": "解密摩斯电码：{morse}", "flag": "CTF{{{answer}}}", "hints": [".代表滴，-代表嗒", "空格分隔字母", "flag全大写"]},
    ],
    "medium": [
        {"title": "栅栏密码{idx}", "desc": "密文：{cipher}，栅栏数：{rails}，请解密", "flag": "CTF{{{answer}}}", "hints": ["栅栏密码按行书写", "按栅栏数分组", "flag格式CTF{{答案}}"]},
        {"title": "维吉尼亚密码{idx}", "desc": "密文：{cipher}，密钥：{key}", "flag": "CTF{{{answer}}}", "hints": ["维吉尼亚是凯撒的扩展", "密钥循环使用", "flag格式CTF{{答案}}"]},
        {"title": "培根密码{idx}", "desc": "用培根密码加密：{text}", "flag": "CTF{{{answer}}}", "hints": ["A和B代表字母", "每5个字符一个字母", "flag全大写"]},
        {"title": "Playfair密码{idx}", "desc": "密钥：{key}，密文：{cipher}", "flag": "CTF{{{answer}}}", "hints": ["5x5矩阵加密", "I/J共用", "flag格式CTF{{答案}}"]},
        {"title": "Ook编码解码{idx}", "desc": "解密：{ook}", "flag": "CTF{{{answer}}}", "hints": ["Ook只有三个符号", "! ?. ", "解码后是flag"]},
    ],
    "hard": [
        {"title": "RSA加密分析{idx}", "desc": "n={n}, e={e}, c={c}, 请解密密文", "flag": "CTF{{{answer}}}", "hints": ["分解n得到p和q", "计算φ(n)=(p-1)(q-1)", "用私钥指数解密"]},
        {"title": "AES ECB模式{idx}", "desc": "已知密钥：{key}，密文(hex)：{cipher}", "flag": "CTF{{{answer}}}", "hints": ["ECB模式简单", "相同块相同密文", "CBC需要IV"]},
        {"title": "DH密钥交换{idx}", "desc": "p={p}, g={g}, A={A}, B={B}", "flag": "CTF{{{answer}}}", "hints": ["计算共享密钥K", "K = A^b mod p", "flag是K的十六进制"]},
        {"title": "椭圆曲线{idx}", "desc": "椭圆曲线y²=x³+ax+b mod p，点G=(x,y)，求nG", "flag": "CTF{{{answer}}}", "hints": ["离散对数问题", "使用暴力或Baby-step", "flag格式CTF{{数字}}"]},
        {"title": "ElGamal加密{idx}", "desc": "p={p}, g={g}, y={y}, C1={c1}, C2={c2}", "flag": "CTF{{{answer}}}", "hints": ["需要私钥x", "m = C2 * (C1^x)^-1 mod p", "flag是m"]},
    ],
    "expert": [
        {"title": "RSA侧信道{idx}", "desc": "时间侧信道：平均耗时{n}ms的签名对应哪些d？", "flag": "CTF{{{answer}}}", "hints": ["HNP问题", "格基规约", "Baby-step Giant-step"]},
        {"title": "AES T表攻击{idx}", "desc": "从T表泄露恢复密钥", "flag": "CTF{{{answer}}}", "hints": ["T表线性分析", "XOR分析", "统计攻击"]},
        {"title": "CRT RSA签名{idx}", "desc": "给定p,q,dp,dq,qinv签名RSA", "flag": "CTF{{{answer}}}", "hints": ["中国剩余定理", "分别模p和q计算", "CRT合并"]},
        {"title": "DH协议攻击{idx}", "desc": "p小，可立方根攻击", "flag": "CTF{{{answer}}}", "hints": ["p-1光滑", "Pollard p-1分解", "求立方根"]},
        {"title": "RSA广播攻击{idx}", "desc": "同一消息用不同n,e加密{e1,e2,e3}", "flag": "CTF{{{answer}}}", "hints": ["中国剩余定理", "广播攻击条件", "Håstad广播"]},
    ]
}

# Web安全题目模板
web_templates = {
    "easy": [
        {"title": "SQL注入-登录绕过{idx}", "desc": "登录页面存在SQL注入，使用Payload绕过", "flag": "CTF{{{answer}}}", "hints": ["admin' or '1'='1", "注释掉后面", "注意引号闭合"]},
        {"title": "XSS-弹窗测试{idx}", "desc": "在搜索框输入XSS payload弹窗", "flag": "CTF{{{answer}}}", "hints": ["<script>alert(1)</script>", "事件触发", "html注入"]},
        {"title": "目录遍历{idx}", "desc": "读取/etc/passwd文件", "flag": "CTF{{{answer}}}", "hints": ["../..//etc/passwd", "路径穿越", "URL编码绕过"]},
        {"title": "URL重定向{idx}", "desc": "重定向到钓鱼页面", "flag": "CTF{{{answer}}}", "hints": ["url参数", "javascript:", "data:URL"]},
        {"title": "HTML注入{idx}", "desc": "在评论区注入HTML", "flag": "CTF{{{answer}}}", "hints": ["<h1>标题", "基本标签", "闭合标签"]},
    ],
    "medium": [
        {"title": "布尔盲注{idx}", "desc": "通过布尔盲注获取admin密码", "flag": "CTF{{{answer}}}", "hints": ["1' and length(password)>1 --", "二分法", "逐字符猜解"]},
        {"title": "时间盲注{idx}", "desc": "使用sleep函数进行时间盲注", "flag": "CTF{{{answer}}}", "hints": ["1' and sleep(3) --", "if条件", "BENCHMARK"]},
        {"title": "存储型XSS{idx}", "desc": "窃取管理员cookie", "flag": "CTF{{{answer}}}", "hints": ["<script>document.cookie</script>", "cookie属性", "httpOnly"]},
        {"title": "CSRF Token绕过{idx}", "desc": "绕过CSRF token提交表单", "flag": "CTF{{{answer}}}", "hints": ["token预测", "token固定", "空token"]},
        {"title": "SSRF内部访问{idx}", "desc": "访问内网http://127.0.0.1:80", "flag": "CTF{{{answer}}}", "hints": ["file://", "dict://", "gopher://"]},
    ],
    "hard": [
        {"title": "SQL注入-堆叠查询{idx}", "desc": "使用堆叠注入执行多语句", "flag": "CTF{{{answer}}}", "hints": [";SELECT", "into outfile", "写入webshell"]},
        {"title": "XSS-CSP绕过{idx}", "desc": "绕过Content-Security-Policy", "flag": "CTF{{{answer}}}", "hints": ["unsafe-inline", "nonce", "JSONP"]},
        {"title": "反序列化RCE{idx}", "desc": "利用PHP反序列化漏洞", "flag": "CTF{{{answer}}}", "hints": ["O:8:\"ClassName\":1:{...}", "Magic方法", "pop链构造"]},
        {"title": "SSTI模板注入{idx}", "desc": "Flask/Jinja2模板注入", "flag": "CTF{{{answer}}}", "hints": ["{{7*7}}", "{{config}}", "{{request}}"]},
        {"title": "XXE外部实体{idx}", "desc": "读取/etc/hostname", "flag": "CTF{{{answer}}}", "hints": ["<!ENTITY", "file://", "expect://"]},
    ],
    "expert": [
        {"title": "JNDI注入RCE{idx}", "desc": "JDK高版本绕过JNDI注入", "flag": "CTF{{{answer}}}", "hints": ["Reference类", "绕过URI检查", "字节码工程"]},
        {"title": "Fastjson反序列化{idx}", "desc": "1.2.47以下版本绕过", "flag": "CTF{{{answer}}}", "hints": ["@type字段", "autoType", "TemplatesImpl"]},
        {"title": "Spring4Shell{idx}", "desc": "CVE-2022-22965利用", "flag": "CTF{{{answer}}}", "hints": ["class.module", "参数覆盖", "Tomcat日志"]},
        {"title": "SQL注入-白盒审计{idx}", "desc": "审计源码找SQL注入点", "flag": "CTF{{{answer}}}", "hints": ["grep搜索", "参数绑定", "预编译"]},
        {"title": "WebSocket攻击{idx}", "desc": "利用WebSocket漏洞", "flag": "CTF{{{answer}}}", "hints": ["wss://", "同源策略", "代理劫持"]},
    ]
}

# 逆向工程题目模板
reverse_templates = {
    "easy": [
        {"title": "字符串搜索{idx}", "desc": "在二进制文件中搜索flag字符串", "flag": "CTF{{{answer}}}", "hints": ["strings命令", "grep搜索", "IDA搜索"]},
        {"title": "简单密码验证{idx}", "desc": "程序需要正确密码", "flag": "CTF{{{answer}}}", "hints": ["分析比较逻辑", "动态调试", "patch跳转"]},
        {"title": "Base64自解码{idx}", "desc": "程序会对输入进行Base64解码", "flag": "CTF{{{answer}}}", "hints": ["动态分析", "关注解码函数", "编码结果对比"]},
        {"title": "伪加密分析{idx}", "desc": "修改压缩包绕过伪加密", "flag": "CTF{{{answer}}}", "hints": ["修改文件头", "全局方式位", "ZipCenOp"]},
        {"title": "简单花指令{idx}", "desc": "识别并去除花指令", "flag": "CTF{{{answer}}}", "hints": ["识别jmp指令", "NOP填充", "SMC自解密"]},
    ],
    "medium": [
        {"title": "CrackMe-注册机{idx}", "desc": "分析算法写出注册机", "flag": "CTF{{{answer}}}", "hints": ["分析验证函数", "写出逆向算法", "CRC校验"]},
        {"title": "算法还原{idx}", "desc": "还原自定义加密算法", "flag": "CTF{{{answer}}}", "hints": ["F5反编译", "识别标准算法", "Python重写"]},
        {"title": "Android APK{idx}", "desc": "逆向APK获取密钥", "flag": "CTF{{{answer}}}", "hints": ["jadx反编译", "搜索关键字符串", "Xposedhook"]},
        {"title": "OLLVM混淆{idx}", "desc": "分析OLLVM控制流平坦化", "flag": "CTF{{{answer}}}", "hints": ["找主分发器", "恢复switch", "angr求解"]},
        {"title": "UPX脱壳{idx}", "desc": "脱去UPX壳并分析", "flag": "CTF{{{answer}}}", "hints": ["upx -d脱壳", "IAT修复", "SEH跳脱壳"]},
    ],
    "hard": [
        {"title": "虚拟机保护{idx}", "desc": "分析自定义字节码虚拟机", "flag": "CTF{{{answer}}}", "hints": ["识别VM结构", "opcode映射", "handler分析"]},
        {"title": "Turing-complete VM{idx}", "desc": "完整VM逆向", "flag": "CTF{{{answer}}}", "hints": ["指令集分析", "内存布局", "符号执行"]},
        {"title": "内核驱动{idx}", "desc": "逆向分析Linux内核模块", "flag": "CTF{{{answer}}}", "hints": ["ioctl接口", "copy_from_user", "符号表"]},
        {"title": "固件逆向{idx}", "desc": "分析路由器固件", "flag": "CTF{{{answer}}}", "hints": ["binwalk提取", "qemu运行", "UART调试"]},
        {"title": "Go二进制逆向{idx}", "desc": "逆向Go编译的程序", "flag": "CTF{{{answer}}}", "hints": ["Go版本识别", "goroutine分析", "string表"]},
    ],
    "expert": [
        {"title": "VMProtect壳{idx}", "desc": "脱去VMProtect虚拟机壳", "flag": "CTF{{{answer}}}", "hints": ["虚拟机识别", "转储内存", "反虚拟机检测"]},
        {"title": "Hypervisor{idx}", "desc": "逆向Hypervisor漏洞利用", "flag": "CTF{{{answer}}}", "hints": ["VT-x分析", "VMX结构", "侧信道"]},
        {"title": "TrustZone{idx}", "desc": "ARM TrustZone安全世界", "flag": "CTF{{{answer}}}", "hints": ["REE/TEE分析", "SMC调用", "密钥提取"]},
        {"title": "UEFI固件{idx}", "desc": "逆向UEFI BIOS固件", "flag": "CTF{{{answer}}}", "hints": ["BIOS提取", "DXE分析", "SMM利用"]},
        {"title": "浏览器漏洞{idx}", "desc": "分析V8引擎漏洞利用", "flag": "CTF{{{answer}}}", "hints": ["TurboFan分析", "GC漏洞", "wasm shellcode"]},
    ]
}

# 杂项题目模板
misc_templates = {
    "easy": [
        {"title": "LSB隐写{idx}", "desc": "PNG图片最低有效位隐写", "flag": "CTF{{{answer}}}", "hints": ["zsteg工具", "最低位提取", "PIL读取"]},
        {"title": "图片元数据{idx}", "desc": "从JPEG EXIF提取信息", "flag": "CTF{{{answer}}}", "hints": ["exiftool", "GPS信息", "相机型号"]},
        {"title": "ZIP明文攻击{idx}", "desc": "已知部分明文进行攻击", "flag": "CTF{{{answer}}}", "hints": ["bkcrack工具", "12字节明文", "火狐搜索"]},
        {"title": "PDF隐写{idx}", "desc": "PDF文档中的隐藏信息", "flag": "CTF{{{answer}}}", "hints": ["binwalk分析", "strings搜索", "Adobe提取"]},
        {"title": "PNG高度修改{idx}", "desc": "修改PNG高度显示隐藏内容", "flag": "CTF{{{answer}}}", "hints": ["CRC校验", "IHDR修改", "高度增加"]},
    ],
    "medium": [
        {"title": "流量分析{idx}", "desc": "从pcap包中提取flag", "flag": "CTF{{{answer}}}", "hints": ["wireshark过滤", "follow流", "导出对象"]},
        {"title": "图片隐写-盲水印{idx}", "desc": "傅里叶变换盲水印", "flag": "CTF{{{answer}}}", "hints": ["FFT变换", "频域提取", "dwt水印"]},
        {"title": "内存取证{idx}", "desc": "分析内存dump获取密码", "flag": "CTF{{{answer}}}", "hints": ["volatility", "密码哈希", "mimikatz"]},
        {"title": "Git泄露{idx}", "desc": "从.git目录恢复源码", "flag": "CTF{{{answer}}}", "hints": ["git log", "git diff", "git fsck"]},
        {"title": "SSH私钥破解{idx}", "desc": "破解SSH RSA私钥密码", "flag": "CTF{{{answer}}}", "hints": ["john破解", "ssh2john", "暴力枚举"]},
    ],
    "hard": [
        {"title": "浏览器取证{idx}", "desc": "从Chrome提取保存密码", "flag": "CTF{{{answer}}}", "hints": ["SQLite数据库", "AES解密", "ChromeDPAPI"]},
        {"title": "VMware取证{idx}", "desc": "分析VMEM提取信息", "flag": "CTF{{{answer}}}", "hints": ["vmware2libvirt", "内存结构", "MFT重建"]},
        {"title": "勒索软件分析{idx}", "desc": "分析勒索软件获取密钥", "flag": "CTF{{{answer}}}", "hints": ["静态分析", "C2通信", "密钥硬编码"]},
        {"title": "蓝牙流量{idx}", "desc": "分析蓝牙BLE通信", "flag": "CTF{{{answer}}}", "hints": ["ubertooth", "gatttool", "密钥派生"]},
        {"title": "固件提取{idx}", "desc": "从路由器提取并解析固件", "flag": "CTF{{{answer}}}", "hints": ["binwalk -e", "squashfs", "LZMA解压"]},
    ],
    "expert": [
        {"title": "LTE/5G信令{idx}", "desc": "分析LTE信令流程漏洞", "flag": "CTF{{{answer}}}", "hints": ["Wireshark LTE", "Nas层", "IMSI捕获"]},
        {"title": "汽车CAN总线{idx}", "desc": "逆向汽车CAN总线", "flag": "CTF{{{answer}}}", "hints": ["can-utils", "ID过滤", "消息注入"]},
        {"title": "IoT固件漏洞{idx}", "desc": "分析IoT设备远程漏洞", "flag": "CTF{{{answer}}}", "hints": ["MIPS/ARM", "bof漏洞", "ROP链构造"]},
        {"title": "GPU取证{idx}", "desc": "从GPU内存提取信息", "flag": "CTF{{{answer}}}", "hints": ["CUDA分析", "显存dump", "OpenCL"]},
        {"title": "量子密码分析{idx}", "desc": "分析量子密钥分发", "flag": "CTF{{{answer}}}", "hints": ["QKD协议", "BB84", "光子数分裂"]},
    ]
}

def generate_caesar(shift=3):
    plaintext = "SECRETFLAG"
    cipher = ""
    for c in plaintext:
        if c.isalpha():
            cipher += chr((ord(c) - ord('A') + shift) % 26 + ord('A'))
        else:
            cipher += c
    return plaintext, cipher, shift

def generate_base64():
    import base64
    text = "HIDDEN"
    encoded = base64.b64encode(text.encode()).decode()
    return text, encoded

def generate_hex():
    text = "HEX"
    hex_str = text.encode().hex().upper()
    return text, hex_str

def generate_challenges():
    challenges = []
    challenge_id = 1

    categories = [
        ("crypto", "密码学", crypto_templates),
        ("web", "Web安全", web_templates),
        ("reverse", "逆向工程", reverse_templates),
        ("misc", "杂项", misc_templates)
    ]

    difficulties = ["easy", "medium", "hard", "expert"]
    difficulty_names = {"easy": "简单", "medium": "中等", "hard": "困难", "expert": "专家"}
    points = {"easy": 100, "medium": 200, "hard": 300, "expert": 500}

    for cat_type, cat_name, templates in categories:
        for diff in difficulties:
            for i in range(313):
                template = templates[diff][i % len(templates[diff])]
                title = template["title"].replace("{idx}", str(i + 1))

                # 生成答案
                if "crypto" in cat_type.lower():
                    if "凯撒" in template["title"]:
                        ans, cipher, shift = generate_caesar(shift=3)
                        desc = template["desc"].replace("{cipher}", cipher).replace("{offset}", str(shift))
                        flag = f"CTF{{{ans}}}"
                    elif "Base64" in template["title"]:
                        ans, b64 = generate_base64()
                        desc = template["desc"].replace("{b64}", b64)
                        flag = f"CTF{{{ans}}}"
                    elif "十六进制" in template["title"]:
                        ans, hex_str = generate_hex()
                        desc = template["desc"].replace("{hex_str}", hex_str)
                        flag = f"CTF{{{ans}}}"
                    else:
                        desc = template["desc"].replace("{idx}", str(i + 1))
                        flag = template["flag"].replace("{answer}", f"{cat_type[:3]}_{diff[:2]}_{challenge_id}")
                else:
                    desc = template["desc"].replace("{idx}", str(i + 1))
                    flag = template["flag"].replace("{answer}", f"{cat_type[:3]}_{diff[:2]}_{challenge_id}")

                challenge = {
                    "id": challenge_id,
                    "title": title,
                    "type": cat_type,
                    "difficulty": diff,
                    "difficulty_cn": difficulty_names[diff],
                    "points": points[diff],
                    "description": desc,
                    "hints": template["hints"],
                    "files": [],
                    "dockerfile": f"FROM ubuntu:20.04\n# {cat_name} {difficulty_names[diff]} challenge",
                    "dockercompose": f"version: '3'\nservices:\n  challenge:\n    image: ubuntu:20.04",
                    "flag": flag,
                    "solveCount": random.randint(50, 300),
                    "successRate": random.randint(40, 90),
                    "avgTime": random.randint(10, 60)
                }
                challenges.append(challenge)
                challenge_id += 1

    return challenges

if __name__ == "__main__":
    challenges = generate_challenges()
    with open("challenges.json", "w", encoding="utf-8") as f:
        json.dump({"challenges": challenges, "total": len(challenges)}, f, ensure_ascii=False, indent=2)
    print(f"生成完成！共 {len(challenges)} 道题目")
