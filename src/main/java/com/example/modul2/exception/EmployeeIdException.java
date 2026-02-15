package com.example.modul2.exception;

public class EmployeeIdException extends RuntimeException {
    public EmployeeIdException(Long id) {
        super("Сотрудник с ID " + id + " не найден");
    }
}
