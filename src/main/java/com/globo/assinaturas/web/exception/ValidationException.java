package com.globo.assinaturas.web.exception;

import org.springframework.http.HttpStatus;

public final class ValidationException extends BaseException {

    public ValidationException(String code, String message) {
        super(code, message, HttpStatus.UNPROCESSABLE_ENTITY);
    }
}