import http from './http'

// CTF 题目 / 靶场 / AI 相关接口
export const getQuestions = () => http.get('/ctf/questions')
export const getQuestion = (id) => http.get(`/ctf/questions/${id}`)
export const generateQuestion = (payload) => http.post('/ctf/generate', payload)
export const deployQuestion = (id) => http.post(`/ctf/deploy/${id}`)
export const stopQuestion = (id) => http.post(`/ctf/stop/${id}`)
export const getCtfStats = () => http.get('/ctf/stats')

// 提交 flag（后端 /api/user/submit，userId 由请求体传入，见后端 UserStatsController）
export const submitAnswer = (payload) => http.post('/user/submit', payload)

// AI 对话（千问）
export const qwenChat = (message) => http.post('/qwen/chat', { message })
