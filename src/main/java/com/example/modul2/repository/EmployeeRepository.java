package com.example.modul2.repository;

import com.example.modul2.model.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository {


        Employee create(Employee employee);
        Optional<Employee> update(Employee employee);
        Optional<Employee> findById(Long id);
        Optional<Employee> findByEmail(String email);
        Optional<Employee> deleteById(Long id);
        List<Employee> findAll();
    }

