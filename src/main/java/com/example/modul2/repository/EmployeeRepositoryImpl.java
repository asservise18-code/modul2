package com.example.modul2.repository;

import com.example.modul2.exception.EmailException;
import com.example.modul2.exception.IdException;
import com.example.modul2.model.Employee;
import lombok.Data;
import org.springframework.stereotype.Repository;

import java.util.*;

@Data
@Repository
public class EmployeeRepositoryImpl implements EmployeeRepository {

    private Map<Long, Employee> employees = new HashMap<>();
    private Long nextId = 1L;

    @Override
    public Employee create(Employee employee) {
        if (employee.getId() != null) {
            throw new IdException();
        }

        if (findByEmail(employee.getEmail()).isPresent()) {
            throw new EmailException(employee.getEmail());
        }

        Long newId = nextId++;
        employee.setId(newId);
        employees.put(newId, employee);
        return employee;
    }

    @Override
    public Optional<Employee> update(Employee employee) {
        if (employee.getId() == null || !employees.containsKey(employee.getId())) {
            return Optional.empty();
        }
        employees.put(employee.getId(), employee);
        return Optional.of(employee);
    }

    @Override
    public Optional<Employee> findById(Long id) {
        return Optional.ofNullable(employees.get(id));
    }

    @Override
    public List<Employee> findAll() {
        return new ArrayList<>(employees.values());
    }

    @Override
    public Optional<Employee> deleteById(Long id) {
        return findById(id)
                .filter(emp -> employees.remove(emp.getId(), emp));
    }

    @Override
    public Optional<Employee> findByEmail(String email) {
        return employees.values().stream()
                .filter(emp -> emp.getEmail() != null &&
                        emp.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }
}
