package com.example.modul2.exception;

import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmailException.class)
    public String handleEmail(EmailException ex) {
        return ex.getMessage();
    }

    @ExceptionHandler(EmployeeIdException.class)
    public String handleEmployeeNotFound(EmployeeIdException ex) {
        return ex.getMessage();
    }

    @ExceptionHandler(PasswordException.class)
    public String handlePassword(PasswordException ex) {
        return ex.getMessage();
    }

    @ExceptionHandler(RoleException.class)
    public String handleRole(RoleException ex) {
        return ex.getMessage();
    }

    @ExceptionHandler(IdException.class)
    public String handleId(IdException ex) {
        return ex.getMessage();
    }
}