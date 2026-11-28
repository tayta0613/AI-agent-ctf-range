import { defineConfig } from 'vite';
import react from '@vitejs/plugin-react';
import { fileURLToPath, URL } from 'node:url';

// 前端工程化配置：
//  - 开发期用 proxy 把 /api 转发到本地后端 8080，前端代码始终用相对路径 /api，不硬编码端口；
//  - 生产期把构建产物直接输出到 Spring Boot 的静态资源目录，打成单 jar 部署。
export default defineConfig({
  plugins: [react()],
  // Horizon UI 模板用 .js 写 JSX（CRA 习惯），需让 esbuild 以 jsx loader 解析 .js 文件
  esbuild: {
    loader: 'jsx',
    include: /\.(js|jsx)$/,
    exclude: /node_modules/,
  },
  resolve: {
    alias: {
      '@': fileURLToPath(new URL('./src', import.meta.url)),
      components: fileURLToPath(new URL('./src/components', import.meta.url)),
      contexts: fileURLToPath(new URL('./src/contexts', import.meta.url)),
      views: fileURLToPath(new URL('./src/views', import.meta.url)),
      layouts: fileURLToPath(new URL('./src/layouts', import.meta.url)),
      assets: fileURLToPath(new URL('./src/assets', import.meta.url)),
      theme: fileURLToPath(new URL('./src/theme', import.meta.url)),
      api: fileURLToPath(new URL('./src/api', import.meta.url)),
      utils: fileURLToPath(new URL('./src/utils', import.meta.url)),
      routes: fileURLToPath(new URL('./src/routes.js', import.meta.url)),
    },
  },
  server: {
    port: 5173,
    proxy: {
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true,
      },
    },
  },
  build: {
    // 直接写进后端 static 目录；emptyOutDir 设为 false，避免清空 sql-injection / xss-challenge 等靶场目录
    outDir: '../src/main/resources/static',
    emptyOutDir: false,
  },
});
