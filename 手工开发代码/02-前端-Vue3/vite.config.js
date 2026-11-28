import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import tailwindcss from '@tailwindcss/vite'
import { fileURLToPath, URL } from 'node:url'

// 前端工程化配置：
//  - 开发期用 proxy 把 /api 转发到本地后端 8080，前端代码始终用相对路径 /api，不硬编码端口；
//  - 生产期把构建产物直接输出到 Spring Boot 的静态资源目录，打成单 jar 部署。
export default defineConfig({
  plugins: [tailwindcss(), vue()],
  resolve: {
    alias: {
      '@': fileURLToPath(new URL('./src', import.meta.url))
    }
  },
  server: {
    port: 5173,
    proxy: {
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true
      }
    }
  },
  build: {
    // 直接写进后端 static 目录；emptyOutDir 设为 false，避免清空 sql-injection / xss-challenge 等靶场目录
    outDir: '../src/main/resources/static',
    emptyOutDir: false
  }
})
