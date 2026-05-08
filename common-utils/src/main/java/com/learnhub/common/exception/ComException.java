package com.learnhub.common.exception;

import com.learnhub.common.result.ResultCode;
import lombok.Getter;

/**
 * @author wzllby
 * @date 2026年04月28日 22:33
 */
@Getter
public class ComException extends RuntimeException {
    private final Integer code;
    private final String message;

    public ComException(ResultCode resultCode) {
        super(resultCode.getMessage());
        this.code = resultCode.getCode();
        this.message = resultCode.getMessage();
    }

    public ComException(Integer code, String message) {
        super(message);
        this.code = code;
        this.message = message;
    }

    public ComException(ResultCode resultCode, String message) {
        super(message);
        this.code = resultCode.getCode();
        this.message = message;
    }
}
