// com.example.common.exception.ServiceException.java
package com.example.common.exception;

public class ServiceException extends RuntimeException {
    private int code;

    public ServiceException(int code, String message) {
        super(message);
        this.code = code;
    }

    public ServiceException(String message) {
        super(message);
        this.code = 500;
    }

    public int getCode() {
        return code;
    }
}