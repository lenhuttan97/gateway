package com.tl.hp.gateway.common.exception.detail;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String message) {
        super(String.format("%s is not found in database!", message));
    }
}
