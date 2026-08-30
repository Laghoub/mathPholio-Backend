package com.example.demo.exception;

import org.springframework.http.HttpStatus;

public class UsernameNotFoundException extends AppException{

    public UsernameNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
