package com.session10_bai2.dto;



import java.time.LocalDateTime;

public class ErrorResponse {

    private int status;
    private String errorType;
    private String message;
    private LocalDateTime timestamp;

    public ErrorResponse(int status, String errorType, String message) {
        this.status = status;
        this.errorType = errorType;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public int getStatus() { return status; }
    public String getErrorType() { return errorType; }
    public String getMessage() { return message; }
    public LocalDateTime getTimestamp() { return timestamp; }
}