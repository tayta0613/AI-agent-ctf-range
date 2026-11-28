<script setup>
import { ref, onMounted, onBeforeUnmount } from 'vue'
import { useRouter } from 'vue-router'
import { useAuthStore } from '@/stores/auth'

const auth = useAuthStore()
const router = useRouter()

const menuOpen = ref(false)
const scrolled = ref(false)

function onScroll() {
  scrolled.value = window.scrollY > 20
}
onMounted(() => window.addEventListener('scroll', onScroll))
onBeforeUnmount(() => window.removeEventListener('scroll', onScroll))

function toggleMenu() {
  menuOpen.value = !menuOpen.value
}

function onGenerate() {
  menuOpen.value = false
  router.push({ name: 'challenges', query: { generate: '1' } })
}

function logout() {
  menuOpen.value = false
  auth.logout()
  router.push('/login')
}
</script>

<template>
  <nav class="apple-nav" :class="{ scrolled }">
    <div class="nav-content">
      <router-link to="/" class="nav-logo">
        <i class="fas fa-shield-halved"></i>
        AI Agent CTF
      </router-link>

      <div class="nav-links">
        <router-link to="/" class="nav-link">首页</router-link>
        <router-link to="/challenges" class="nav-link" active-class="active">挑战赛</router-link>
        <router-link to="/challenges" class="nav-link">API</router-link>
        <router-link to="/challenges" class="nav-link">关于</router-link>
      </div>

      <button class="nav-cta" @click="onGenerate">
        <i class="fas fa-plus"></i>
        生成题目
      </button>

      <div class="nav-auth-dropdown">
        <button class="nav-auth-btn" @click="toggleMenu">
          <i class="fas fa-user"></i>
          {{ auth.isLoggedIn ? auth.username : '账号' }}
          <i class="fas fa-chevron-down" style="font-size: 10px; margin-left: 4px"></i>
        </button>
        <div class="nav-auth-menu" :class="{ show: menuOpen }">
          <template v-if="auth.isLoggedIn">
            <a class="auth-menu-item" href="#" @click.prevent="logout">
              <i class="fas fa-sign-out-alt"></i>
              退出登录
            </a>
          </template>
          <template v-else>
            <router-link class="auth-menu-item" to="/login" @click="menuOpen = false">
              <i class="fas fa-sign-in-alt"></i>
              登录
            </router-link>
            <router-link class="auth-menu-item" :to="{ path: '/login', query: { mode: 'register' } }" @click="menuOpen = false">
              <i class="fas fa-user-plus"></i>
              注册
            </router-link>
          </template>
        </div>
      </div>
    </div>
  </nav>
</template>

<style scoped>
.apple-nav {
  background: rgba(255, 255, 255, 0.8);
  backdrop-filter: blur(20px);
  border-bottom: 1px solid rgba(0, 0, 0, 0.1);
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  z-index: 9999;
  transition: all 0.3s ease;
}

.apple-nav.scrolled {
  background: rgba(255, 255, 255, 0.95);
  box-shadow: 0 2px 20px rgba(0, 0, 0, 0.1);
}

.nav-content {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 48px;
}

.nav-logo {
  display: flex;
  align-items: center;
  font-size: 21px;
  font-weight: 600;
  color: var(--primary-text);
}

.nav-logo i {
  margin-right: 8px;
  background: linear-gradient(135deg, var(--accent-blue), var(--accent-green));
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}

.nav-links {
  display: flex;
  align-items: center;
  gap: 32px;
}

.nav-link {
  color: var(--primary-text);
  font-size: 14px;
  opacity: 0.8;
  transition: all 0.2s ease;
}

.nav-link:hover {
  opacity: 1;
  color: var(--accent-blue);
}

.nav-link.active {
  opacity: 1;
  color: var(--accent-blue);
  font-weight: 500;
}

.nav-cta {
  background: linear-gradient(135deg, var(--accent-blue), #0056cc);
  color: #fff;
  padding: 8px 16px;
  border-radius: 18px;
  font-size: 14px;
  font-weight: 500;
  box-shadow: 0 2px 8px rgba(0, 122, 255, 0.3);
  display: inline-flex;
  align-items: center;
  gap: 6px;
  transition: all 0.2s ease;
}

.nav-cta:hover {
  transform: translateY(-1px);
  box-shadow: 0 4px 16px rgba(0, 122, 255, 0.4);
}

.nav-auth-dropdown {
  position: relative;
  margin-left: 12px;
}

.nav-auth-btn {
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 8px 14px;
  background: #fff;
  border: 1px solid var(--border-color);
  border-radius: 18px;
  font-size: 14px;
  font-weight: 500;
  color: var(--primary-text);
  transition: all 0.2s ease;
}

.nav-auth-btn:hover {
  background: var(--secondary-bg);
  border-color: var(--accent-blue);
}

.nav-auth-menu {
  position: absolute;
  top: 100%;
  right: 0;
  margin-top: 8px;
  background: #fff;
  border: 1px solid var(--border-color);
  border-radius: var(--radius-md);
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.15);
  overflow: hidden;
  opacity: 0;
  visibility: hidden;
  transform: translateY(-10px);
  transition: all 0.2s ease;
  z-index: 1000;
  min-width: 140px;
}

.nav-auth-menu.show {
  opacity: 1;
  visibility: visible;
  transform: translateY(0);
}

.auth-menu-item {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 12px 16px;
  font-size: 14px;
  color: var(--primary-text);
  transition: all 0.2s ease;
}

.auth-menu-item:hover {
  background: var(--secondary-bg);
  color: var(--accent-blue);
}

.auth-menu-item i {
  width: 16px;
  color: var(--secondary-text);
}

.auth-menu-item:hover i {
  color: var(--accent-blue);
}
</style>
