package com.example.modul2.exception;

public class IdException extends RuntimeException {
    public IdException() {
        super("ID не должен быть задан при создании");
    }
}