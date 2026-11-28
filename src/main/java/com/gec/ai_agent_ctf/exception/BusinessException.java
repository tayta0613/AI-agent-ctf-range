package com.gec.ai_agent_ctf.exception;

/**
 * 业务异常：由业务代码主动抛出，被全局异常处理器统一捕获后返回给前端。
 */
public class BusinessException extends RuntimeException {

    private final int code;

    public BusinessException(String message) {
        super(message);
        this.code = 500;
    }

    public BusinessException(int code, String message) {
        super(message);
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}
