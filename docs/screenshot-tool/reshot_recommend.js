const puppeteer = require('puppeteer-core');

const EDGE = 'C:/Program Files (x86)/Microsoft/Edge/Application/msedge.exe';
const BASE = 'http://127.0.0.1:8899/';
const OUT = 'D:/Project/ai_agent_CTF/docs/screenshots/';

const FAKE_USER = { id: 1, username: 'CTF学习者', role: 'user', token: 'demo-token' };
const sleep = (ms) => new Promise((r) => setTimeout(r, ms));

// 模拟推荐接口返回的个性化题目推荐数据（与后端 RecommendationDTO 字段一致）
const REC_DATA = {
  code: 200,
  data: [
    { questionId: 1, title: 'SQL注入-登录绕过', category: 'web', difficulty: 'easy', score: 100, recommendScore: 96, description: '掌握最基本的 SQL 注入手法，绕过登录验证。', reason: '5位与你解题风格相似的用户都攻克了此题', similarUsersCount: 5, estimatedTime: 15 },
    { questionId: 3, title: '凯撒密码解密', category: 'crypto', difficulty: 'easy', score: 100, recommendScore: 88, description: '经典移位密码的识别与暴力破解。', reason: '适合当前阶段巩固密码学基础', similarUsersCount: 4, estimatedTime: 10 },
    { questionId: 8, title: '流量分析-黑客攻击', category: 'misc', difficulty: 'medium', score: 200, recommendScore: 81, description: '从 pcap 流量包中还原攻击过程并定位关键信息。', reason: '与你的薄弱题型互补，提升综合能力', similarUsersCount: 3, estimatedTime: 25 }
  ]
};

async function main() {
  const browser = await puppeteer.launch({
    executablePath: EDGE,
    headless: true,
    args: ['--no-sandbox', '--disable-gpu', '--hide-scrollbars'],
    defaultViewport: { width: 1440, height: 900, deviceScaleFactor: 2 },
  });

  const page = await browser.newPage();
  await page.evaluateOnNewDocument((u, rec) => {
    localStorage.setItem('currentUser', JSON.stringify(u));
    const origFetch = window.fetch;
    window.fetch = function (url, opts) {
      const u = String(url);
      // 校验登录态时返回成功，避免跳转登录页
      if (u.indexOf('/api/user/me') >= 0) {
        return Promise.resolve(new Response(JSON.stringify({
          code: 200,
          data: { userId: u.id, username: u.username, role: u.role, token: u.token },
        }), { status: 200, headers: { 'Content-Type': 'application/json' } }));
      }
      // 拦截推荐接口，返回模拟的个性化推荐卡片
      if (u.indexOf('/api/recommend/questions') >= 0) {
        return Promise.resolve(new Response(JSON.stringify(rec), { status: 200, headers: { 'Content-Type': 'application/json' } }));
      }
      return origFetch.apply(this, arguments);
    };
  }, FAKE_USER, REC_DATA);

  await page.goto(BASE + 'profile.html', { waitUntil: 'load', timeout: 30000 });
  await sleep(4500);

  // 定位「为你推荐」卡片并截图（仅截取该功能卡片，突出智能推荐功能）
  const card = await page.evaluateHandle(() => {
    const h2s = Array.from(document.querySelectorAll('h2.card-title'));
    const h2 = h2s.find(el => el.textContent.indexOf('为你推荐') >= 0);
    return h2 ? h2.closest('.content-card') : null;
  });
  const el = card.asElement();
  if (!el) {
    console.log('ERROR: 未找到「为你推荐」卡片');
    await page.screenshot({ path: OUT + '10-recommend.png', type: 'png' });
  } else {
    await el.screenshot({ path: OUT + '10-recommend.png', type: 'png' });
  }
  console.log('最终 url =', page.url());
  console.log('OK 10-recommend.png');

  await browser.close();
  console.log('DONE');
}

main().catch((e) => {
  console.error(e);
  process.exit(1);
});
