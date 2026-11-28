const puppeteer = require('puppeteer-core');

const EDGE = 'C:/Program Files (x86)/Microsoft/Edge/Application/msedge.exe';
const BASE = 'http://127.0.0.1:8899/';
const OUT = 'D:/Project/ai_agent_CTF/docs/screenshots/';

const FAKE_USER = { id: 1, username: 'CTF学习者', role: 'user', token: 'demo-token' };

const sleep = (ms) => new Promise((r) => setTimeout(r, ms));

async function main() {
  const browser = await puppeteer.launch({
    executablePath: EDGE,
    headless: true,
    args: ['--no-sandbox', '--disable-gpu', '--hide-scrollbars'],
    defaultViewport: { width: 1440, height: 900, deviceScaleFactor: 2 },
  });

  async function shot(name, url, opts = {}) {
    const { login = true, waitSel = null, waitMs = 2000, prepare = null } = opts;
    const page = await browser.newPage();
    page.setDefaultTimeout(30000);
    if (login) {
      await page.evaluateOnNewDocument((u) => {
        localStorage.setItem('currentUser', JSON.stringify(u));
      }, FAKE_USER);
    }
    await page.goto(BASE + url, { waitUntil: 'load', timeout: 30000 });
    if (waitSel) {
      await page.waitForSelector(waitSel, { timeout: 30000 });
    }
    await sleep(waitMs);
    if (prepare) await prepare(page);
    await page.screenshot({ path: OUT + name, type: 'png' });
    console.log('OK  ' + name);
    await page.close();
  }

  // 1. 首页（hero）
  await shot('01-index.png', 'index.html', { login: false, waitMs: 4000 });

  // 2. 登录页（登录 tab）
  await shot('02-login.png', 'login.html', { login: false, waitSel: '.form-tabs', waitMs: 1500 });

  // 3. 注册 tab
  await shot('03-register.png', 'login.html', {
    login: false,
    waitSel: '.form-tabs',
    waitMs: 800,
    prepare: async (p) => {
      await p.click('.form-tabs .form-tab:nth-child(2)');
      await sleep(700);
    },
  });

  // 4. 挑战题目列表
  await shot('04-challenges.png', 'challenges.html', { login: true, waitSel: '.challenge-card', waitMs: 2500 });

  // 5. 题目详情弹窗
  await shot('05-challenge-detail.png', 'challenges.html', {
    login: true,
    waitSel: '.challenge-card',
    waitMs: 1200,
    prepare: async (p) => {
      await p.click('.challenge-card');
      await p.waitForSelector('#challengeModal.active', { timeout: 10000 });
      await sleep(800);
    },
  });

  // 6. AI 出题对话框
  await shot('06-ai-generate.png', 'challenges.html', {
    login: true,
    waitSel: '.challenge-card',
    waitMs: 1000,
    prepare: async (p) => {
      await p.click('button[onclick="generateNewChallenge()"]');
      await p.waitForSelector('#generateModal.active', { timeout: 10000 });
      await sleep(800);
    },
  });

  // 7. AI 助手（详情弹窗内滚动到 AI 区）
  await shot('07-ai-assistant.png', 'challenges.html', {
    login: true,
    waitSel: '.challenge-card',
    waitMs: 1200,
    prepare: async (p) => {
      await p.click('.challenge-card');
      await p.waitForSelector('#challengeModal.active', { timeout: 10000 });
      await p.evaluate(() => {
        const m = document.querySelector('#challengeModal .modal-body');
        if (m) m.scrollTop = m.scrollHeight;
      });
      await sleep(900);
    },
  });

  // 8. 管理后台
  await shot('08-admin.png', 'admin.html', { login: true, waitMs: 5000 });

  // 9. 个人中心
  await shot('09-profile.png', 'profile.html', { login: true, waitMs: 3500 });

  await browser.close();
  console.log('ALL DONE');
}

main().catch((e) => {
  console.error(e);
  process.exit(1);
});
