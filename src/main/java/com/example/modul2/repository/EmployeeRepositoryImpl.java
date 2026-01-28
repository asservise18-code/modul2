package com.example.modul2.repository;

import com.example.modul2.model.Employee;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class EmployeeRepositoryImpl implements EmployeeRepository {


    private Map<Long, Employee> employees = new HashMap<>();
    private Long nextId = 1L;

    public EmployeeRepositoryImpl() {}

    @Override
    public Employee create(Employee employee) {
        if (employee.getId() != null) {
            throw new IllegalArgumentException("ID не должен быть задан при создании");
        }

        if (findByEmail(employee.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email уже используется");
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
        return employees.entrySet().stream()
                .filter(entry -> entry.getKey().equals(id))
                .map(Map.Entry::getValue)
                .findFirst();
    }

    @Override
    public List<Employee> findAll(){
        return employees.entrySet()
                .stream()
                .map(Map.Entry::getValue)
                .collect(Collectors.toList());
    }
    @Override
    public Optional<Employee> deleteById(Long id) {
        return findById(id)
                .filter(emp -> employees.remove(emp.getId(), emp));
    }

    @Override
    public Optional<Employee> findByEmail(String email) {
        return employees.entrySet()
                .stream()
                .map(Map.Entry::getValue)      // Long,Employee → Employee
                .filter(emp -> emp.getEmail() != null)
                .filter(emp -> emp.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }


}
