package com.security.demo.Exception;

import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
public class ApiResponse {
    private String message;
    private LocalDateTime timestamp;
    private HttpStatus status;

    public ApiResponse(String message, HttpStatus status) {
        this.timestamp = LocalDateTime.now();
        this.message = message;
        this.status = status;
    }

}
