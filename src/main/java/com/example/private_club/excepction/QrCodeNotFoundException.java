package com.example.private_club.excepction;

public class QrCodeNotFoundException extends ResourceNotFoundException {
    public QrCodeNotFoundException(String message) {
        super(message);
    }
}
