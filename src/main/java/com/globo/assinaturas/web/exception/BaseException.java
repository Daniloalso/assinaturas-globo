package com.globo.assinaturas.web.exception;

import org.springframework.http.HttpStatus;

public sealed abstract class BaseException extends RuntimeException
        permits NotFoundException, ConflictException, ValidationException {

    private final String code;
    private final HttpStatus status;

    protected BaseException(String code, String message, HttpStatus status) {
        super(message);
        this.code = code;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public HttpStatus getStatus() {
        return status;
    }
}