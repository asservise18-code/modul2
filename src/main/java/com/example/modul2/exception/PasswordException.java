package com.example.modul2.exception;

public class PasswordException extends RuntimeException {
    public PasswordException() {
        super("Пароль должен содержать минимум 6 символов");
    }
}
