package com.example.private_club.exepction;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalHandlerException {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity< String> handleResourceNotFoundException(ResourceNotFoundException ex) {
        return ResponseEntity.status(404).body((ex.getMessage()));
    }
}
