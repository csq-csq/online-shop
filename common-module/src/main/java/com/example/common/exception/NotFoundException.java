// com.example.common.exception.NotFoundException.java
package com.example.common.exception;

public class NotFoundException extends ServiceException {
    public NotFoundException(String message) {
        super(404, message);
    }
}