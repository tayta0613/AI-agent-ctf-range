import http from './http'

// 用户相关接口。后端统一返回 Result，经 http 拦截器解包后此处直接拿到 data。
export const login = (payload) => http.post('/user/login', payload)
export const register = (payload) => http.post('/user/register', payload)
export const fetchMe = () => http.get('/user/me')
export const getUserStats = (userId) => http.get(`/user/stats/${userId}`)
export const getPlatformStats = () => http.get('/user/stats')
