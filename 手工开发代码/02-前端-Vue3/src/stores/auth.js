import { defineStore } from 'pinia'
import { login as apiLogin, register as apiRegister, fetchMe as apiFetchMe } from '@/api/user'

const USER_KEY = 'currentUser'

function readStored() {
  try {
    const raw = localStorage.getItem(USER_KEY)
    return raw ? JSON.parse(raw) : null
  } catch {
    return null
  }
}

// 统一字段命名：后端返回 {token,userId,username,role}，前端 store 存 {id,username,role,token}
function normalize(data) {
  return {
    id: data.userId ?? data.id,
    username: data.username,
    role: data.role,
    token: data.token
  }
}

export const useAuthStore = defineStore('auth', {
  state: () => ({
    user: readStored()
  }),
  getters: {
    isLoggedIn: (s) => !!s.user && !!s.user.token,
    token: (s) => (s.user && s.user.token) || '',
    userId: (s) => (s.user && s.user.id) || null,
    username: (s) => (s.user && s.user.username) || ''
  },
  actions: {
    persist(user) {
      this.user = user
      localStorage.setItem(USER_KEY, JSON.stringify(user))
    },
    async login(username, password) {
      const user = normalize(await apiLogin({ username, password }))
      this.persist(user)
      return user
    },
    async register(username, password, email) {
      const user = normalize(await apiRegister({ username, password, email }))
      this.persist(user)
      return user
    },
    async fetchMe() {
      const user = normalize(await apiFetchMe())
      this.persist(user)
      return user
    },
    logout() {
      this.user = null
      localStorage.removeItem(USER_KEY)
    }
  }
})
