package com.globo.assinaturas.web.response;

public record ApiError(
        String code,
        String message,
        String path
) {}