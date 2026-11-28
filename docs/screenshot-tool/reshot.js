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

  // ---- 09-profile：个人中心 ----
  {
    const page = await browser.newPage();
    await page.evaluateOnNewDocument((u) => {
      localStorage.setItem('currentUser', JSON.stringify(u));
    }, FAKE_USER);
    await page.goto(BASE + 'profile.html', { waitUntil: 'load', timeout: 30000 });
    await sleep(4000);
    // 确认没有跳转到登录页
    const url = page.url();
    if (url.includes('login')) {
      console.log('WARN profile 跳转到了登录页:', url);
    }
    await page.screenshot({ path: OUT + '09-profile.png', type: 'png' });
    console.log('OK 09-profile.png  url=' + url);
    await page.close();
  }

  // ---- 07-ai-assistant：AI 助手（提问并得到回答，区别于详情弹窗） ----
  {
    const page = await browser.newPage();
    await page.evaluateOnNewDocument((u) => {
      localStorage.setItem('currentUser', JSON.stringify(u));
    }, FAKE_USER);
    await page.goto(BASE + 'challenges.html', { waitUntil: 'load', timeout: 30000 });
    await page.waitForSelector('.challenge-card', { timeout: 30000 });
    await sleep(1500);
    await page.click('.challenge-card');
    await page.waitForSelector('#challengeModal.active', { timeout: 10000 });
    await sleep(800);
    // 在 AI 输入框输入问题并点击发送
    await page.type('#aiInput', '这道题的解题思路是什么？');
    await page.click('.ai-send');
    await sleep(2500); // 等待 mock AI 响应渲染
    await page.screenshot({ path: OUT + '07-ai-assistant.png', type: 'png' });
    console.log('OK 07-ai-assistant.png');
    await page.close();
  }

  await browser.close();
  console.log('DONE');
}

main().catch((e) => {
  console.error(e);
  process.exit(1);
});
