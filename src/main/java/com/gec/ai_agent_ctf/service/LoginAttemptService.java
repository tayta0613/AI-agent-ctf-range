package com.gec.ai_agent_ctf.service;

import org.springframework.stereotype.Component;

import java.util.concurrent.ConcurrentHashMap;

/**
 * 登录重试限制：内存级防暴力破解。
 * 连续失败达到阈值后，账号被临时锁定一段时间。
 * 单机部署适用；集群环境需替换为 Redis 等共享存储。
 */
@Component
public class LoginAttemptService {

    /** 最大连续失败次数 */
    private static final int MAX_ATTEMPTS = 5;

    /** 锁定时间（毫秒）：10 分钟 */
    private static final long LOCK_MS = 10 * 60 * 1000L;

    private final ConcurrentHashMap<String, Integer> failCount = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Long> lockUntil = new ConcurrentHashMap<>();

    /** 是否处于锁定状态 */
    public boolean isLocked(String username) {
        Long until = lockUntil.get(username);
        if (until == null) {
            return false;
        }
        if (System.currentTimeMillis() < until) {
            return true;
        }
        // 锁定已过期，清理计数
        lockUntil.remove(username);
        failCount.remove(username);
        return false;
    }

    /** 记录一次失败，达到阈值则锁定 */
    public void recordFailure(String username) {
        int count = failCount.merge(username, 1, Integer::sum);
        if (count >= MAX_ATTEMPTS) {
            lockUntil.put(username, System.currentTimeMillis() + LOCK_MS);
            failCount.put(username, 0);
        }
    }

    /** 登录成功，清除计数 */
    public void clear(String username) {
        failCount.remove(username);
        lockUntil.remove(username);
    }

    /** 剩余可尝试次数（可选，供前端提示） */
    public int remainingAttempts(String username) {
        Integer count = failCount.get(username);
        if (count == null) {
            return MAX_ATTEMPTS;
        }
        return Math.max(0, MAX_ATTEMPTS - count);
    }
}
