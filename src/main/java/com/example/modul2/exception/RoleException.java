package com.example.modul2.exception;

public class RoleException extends RuntimeException {
    public RoleException() {
        super("Роль должна быть MANAGER или ADMIN");
    }
}
