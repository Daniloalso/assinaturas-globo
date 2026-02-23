package com.globo.assinaturas.web.advice;

import com.globo.assinaturas.infrastructure.config.BaseLogger;
import com.globo.assinaturas.web.exception.BaseException;
import com.globo.assinaturas.web.exception.ConflictException;
import com.globo.assinaturas.web.exception.NotFoundException;
import com.globo.assinaturas.web.exception.ValidationException;
import com.globo.assinaturas.web.response.ApiError;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import io.micrometer.tracing.Tracer;

@RestControllerAdvice
public class GlobalExceptionHandler extends BaseLogger {

    private final Tracer tracer;

    public GlobalExceptionHandler(Tracer tracer) {
        this.tracer = tracer;
    }

    @ExceptionHandler(BaseException.class)
    public ResponseEntity<ApiError> handleDomainException(
            BaseException ex,
            HttpServletRequest request
    ) {
        var currentSpan = tracer.currentSpan();

        if (currentSpan != null) {
            currentSpan.tag("error.message", ex.getMessage());
            currentSpan.tag("error.code", ex.getCode());
        }

        ApiError error = new ApiError(
                ex.getCode(),
                ex.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity
                .status(mapStatus(ex))
                .body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidationException(
            MethodArgumentNotValidException ex,
            HttpServletRequest request
    ) {

        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .findFirst()
                .orElse("Validation error");


        ApiError error = new ApiError(
                "VALIDATION_ERROR",
                message,
                request.getRequestURI()
        );


        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGenericException(
            Exception ex,
            HttpServletRequest request
    ) {
        var currentSpan = tracer.currentSpan();

        if (currentSpan != null) {
            currentSpan.tag("error.message", ex.getMessage());
            currentSpan.tag("error.code", "INTERNAL_ERROR");
        }

        ApiError error = new ApiError(
                "INTERNAL_ERROR",
                ex.getMessage(),
                request.getRequestURI()
        );

        log.error(ex.getMessage(), ex);

        return ResponseEntity.internalServerError().body(error);
    }

    private org.springframework.http.HttpStatus mapStatus(BaseException ex) {

        return switch (ex) {
            case NotFoundException ignored -> HttpStatus.NOT_FOUND;
            case ConflictException ignored ->  HttpStatus.CONFLICT;
            case ValidationException ignored -> HttpStatus.UNPROCESSABLE_ENTITY;
        };
    }
}