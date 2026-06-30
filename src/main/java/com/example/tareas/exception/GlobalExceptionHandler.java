package com.example.tareas.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> manejarError(Exception e) {

        return new ResponseEntity<>(
                "Ocurrió un error: " + e.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }

}