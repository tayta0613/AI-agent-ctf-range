import React, { createContext, useContext, useMemo, useState } from 'react';
import { login as apiLogin, register as apiRegister, fetchMe as apiFetchMe } from 'api/user';

const USER_KEY = 'currentUser';
const AuthContext = createContext(null);

function readStored() {
  try {
    const raw = localStorage.getItem(USER_KEY);
    return raw ? JSON.parse(raw) : null;
  } catch {
    return null;
  }
}

// 统一字段命名：后端返回 {token,userId,username,role}，前端 store 存 {id,username,role,token}
function normalize(data) {
  return {
    id: data.userId ?? data.id,
    username: data.username,
    role: data.role,
    token: data.token,
  };
}

export function AuthProvider({ children }) {
  const [user, setUser] = useState(readStored);

  const persist = (u) => {
    setUser(u);
    if (u) {
      localStorage.setItem(USER_KEY, JSON.stringify(u));
    } else {
      localStorage.removeItem(USER_KEY);
    }
  };

  const value = useMemo(
    () => ({
      user,
      isLoggedIn: !!user && !!user.token,
      token: (user && user.token) || '',
      userId: (user && user.id) || null,
      username: (user && user.username) || '',
      async login(username, password) {
        const u = normalize(await apiLogin({ username, password }));
        persist(u);
        return u;
      },
      async register(username, password, email) {
        const u = normalize(await apiRegister({ username, password, email }));
        persist(u);
        return u;
      },
      async fetchMe() {
        const u = normalize(await apiFetchMe());
        persist(u);
        return u;
      },
      logout() {
        persist(null);
      },
    }),
    [user],
  );

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}

export function useAuth() {
  return useContext(AuthContext);
}
