package com.globo.assinaturas.web.exception;

import org.springframework.http.HttpStatus;

public final class ConflictException extends BaseException {

    public ConflictException(String code, String message) {
        super(code, message, HttpStatus.CONFLICT);
    }
}