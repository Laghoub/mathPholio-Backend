package com.example.demo.exception;

import lombok.Data;
import org.springframework.http.HttpStatus;

@Data
public abstract class AppException extends RuntimeException {

    private final HttpStatus status;

    protected AppException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }

}
