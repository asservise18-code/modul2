package com.example.modul2.exception;

public class EmailException extends RuntimeException {
    public EmailException(String email) {
        super("Email '" + email + "' уже используется");
    }
}
