/**
 * auth.js — 统一的登录态管理（JWT 身份认证）
 *
 * 职责：
 *   1. 读写 localStorage 中的用户信息（含 JWT token）
 *   2. 提供 authFetch()：自动在请求头附加 `Authorization: Bearer <token>`
 *   3. 提供 validateToken()：调用后端 /api/user/me 校验 token 是否有效
 *   4. 提供 logout()：清除登录态并跳转登录页
 *
 * 用法：在页面 <head> 中先引入本文件，再引入页面自身脚本。
 *       const Auth = ...;  const API_BASE = 'http://localhost:8080';
 */

// 后端 API 根地址（生产环境请改为实际域名）
const API_BASE = 'http://localhost:8080';

const Auth = (function () {
    // localStorage 中保存用户信息的键名，需与 login.html 保持一致
    const USER_KEY = 'currentUser';

    /**
     * 读取当前登录用户对象，未登录或解析失败时返回 null
     * 结构：{ id, username, role, token }
     */
    function getUser() {
        try {
            const raw = localStorage.getItem(USER_KEY);
            return raw ? JSON.parse(raw) : null;
        } catch (e) {
            return null;
        }
    }

    /** 返回 JWT token，未登录返回 null */
    function getToken() {
        const u = getUser();
        return u ? (u.token || null) : null;
    }

    /** 返回当前用户 ID（兼容 id / userId 两种字段名） */
    function getUserId() {
        const u = getUser();
        if (!u) return null;
        return (u.id != null) ? u.id : (u.userId != null ? u.userId : null);
    }

    /** 返回当前用户名 */
    function getUsername() {
        const u = getUser();
        return u ? (u.username || '用户') : '用户';
    }

    /** 保存用户信息（登录/注册成功后调用） */
    function setUser(user) {
        localStorage.setItem(USER_KEY, JSON.stringify(user));
    }

    /** 清除登录态 */
    function clear() {
        localStorage.removeItem(USER_KEY);
    }

    /** 是否已登录（仅判断本地是否存在 token，不校验有效性） */
    function isLoggedIn() {
        return !!getToken();
    }

    /**
     * 带认证的 fetch 封装：自动附加 `Authorization: Bearer <token>` 请求头。
     * 用法与原生 fetch 一致，例如：
     *   Auth.authFetch(`${API_BASE}/api/recommend/questions?userId=1`)
     */
    function authFetch(url, options) {
        options = options || {};
        options.headers = options.headers || {};
        const token = getToken();
        if (token) {
            options.headers['Authorization'] = 'Bearer ' + token;
        }
        // JSON 请求体自动补 Content-Type
        if (options.body && typeof options.body === 'string' &&
            !options.headers['Content-Type']) {
            options.headers['Content-Type'] = 'application/json';
        }
        return fetch(url, options);
    }

    /**
     * 校验 token 是否有效：调用后端 /api/user/me。
     * 返回 Promise<boolean>。
     */
    function validateToken() {
        const token = getToken();
        if (!token) return Promise.resolve(false);
        return authFetch(API_BASE + '/api/user/me')
            .then(function (res) { return res.ok ? res.json() : null; })
            .then(function (data) { return !!(data && data.code === 200); })
            .catch(function () { return false; });
    }

    /**
     * 退出登录：清除本地登录态并跳转登录页。
     * @param {boolean} needConfirm 是否弹窗确认，默认 true
     */
    function logout(needConfirm) {
        if (needConfirm === false || confirm('确定要退出登录吗？')) {
            clear();
            window.location.href = 'login.html';
        }
    }

    return {
        getUser: getUser,
        getToken: getToken,
        getUserId: getUserId,
        getUsername: getUsername,
        setUser: setUser,
        clear: clear,
        isLoggedIn: isLoggedIn,
        authFetch: authFetch,
        validateToken: validateToken,
        logout: logout
    };
})();

// 暴露到 window，便于页面内联 onclick 与调试时直接访问
window.Auth = Auth;

/**
 * 根据登录态刷新导航栏「账号」按钮与下拉菜单（所有页面共用）。
 *   - 已登录：按钮显示头像 + 用户名；菜单含「个人中心」「退出登录」，管理员额外显示「管理后台」
 *   - 未登录：按钮显示「账号」；菜单含「登录」「注册」「管理后台」
 * 页面在 DOMContentLoaded 时调用一次即可。
 */
function updateAuthNav() {
    var btn = document.querySelector('.nav-auth-btn');
    var menu = document.getElementById('authDropdownMenu');
    if (!btn || !menu) return;

    var user = Auth.getUser();
    if (user) {
        var initial = (user.username || 'U').charAt(0).toUpperCase();
        btn.innerHTML =
            '<span style="width:28px;height:28px;border-radius:50%;background:linear-gradient(135deg,#007aff,#5856d6);color:#fff;display:inline-flex;align-items:center;justify-content:center;font-size:13px;font-weight:600;">' + initial + '</span>' +
            '<span>' + (user.username || '用户') + '</span>' +
            '<i class="fas fa-chevron-down" style="font-size:10px;"></i>';

        var html = '<a href="profile.html" class="auth-menu-item"><i class="fas fa-user-circle"></i> 个人中心</a>';
        if (user.role === 'admin') {
            html += '<a href="admin.html" class="auth-menu-item"><i class="fas fa-cog"></i> 管理后台</a>';
        }
        html += '<div style="border-top:1px solid var(--border-color);margin:8px 0;"></div>';
        html += '<a href="login.html" class="auth-menu-item" onclick="Auth.logout();return false;"><i class="fas fa-sign-out-alt"></i> 退出登录</a>';
        menu.innerHTML = html;
    }
}
