package com.tl.hp.gateway.common.exception.detail;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}
