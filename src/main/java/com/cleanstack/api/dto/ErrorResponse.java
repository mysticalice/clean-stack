package com.cleanstack.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Map;

public record ErrorResponse(ErrorDetail error) {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record ErrorDetail(
        String code,
        String message,
        Map<String, String> fields
    ) {}

    public static ErrorResponse notFound(String message) {
        return new ErrorResponse(new ErrorDetail("NOT_FOUND", message, null));
    }

    public static ErrorResponse validation(Map<String, String> fields) {
        return new ErrorResponse(new ErrorDetail("VALIDATION_ERROR", "Dados inválidos", fields));
    }
}
