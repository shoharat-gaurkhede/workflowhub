package com.workflowhub.common.response;

import java.time.LocalDateTime;
import java.util.List;

public class ValidationErrorResponse {
    private final LocalDateTime timestamp;
    private final int status;
    private final String message;
    private final List<String> errors;

    public ValidationErrorResponse(LocalDateTime timestamp, int status, String message, List<String> errors) {
        this.timestamp = timestamp;
        this.status = status;
        this.message = message;
        this.errors = List.copyOf(errors);
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public int getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public List<String> getErrors() {
        return errors;
    }
}
