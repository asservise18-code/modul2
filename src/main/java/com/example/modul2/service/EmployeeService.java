package com.example.modul2.service;

import com.example.modul2.dto.EmployeeRequestDto;
import com.example.modul2.dto.EmployeeResponseDto;
import com.example.modul2.exception.EmailException;
import com.example.modul2.exception.EmployeeIdException;
import com.example.modul2.exception.PasswordException;
import com.example.modul2.exception.RoleException;
import com.example.modul2.mapper.EmployeeMapper;
import com.example.modul2.model.Employee;
import com.example.modul2.model.Role;
import com.example.modul2.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public EmployeeResponseDto create(EmployeeRequestDto dto) {
        validateCreateRequest(dto);
        Employee employee = EmployeeMapper.toEntity(dto);
        Employee saved = repository.create(employee);
        return EmployeeMapper.toResponseDto(saved);
    }

    private void validateCreateRequest(EmployeeRequestDto dto) {
        if (repository.findByEmail(dto.getEmail()).isPresent()) {
            throw new EmailException(dto.getEmail());
        }
        if (dto.getPassword().length() < 6) {
            throw new PasswordException();
        }
        if (!dto.getRole().equals(Role.MANAGER) &&
                !dto.getRole().equals(Role.ADMIN)) {
            throw new RoleException();
        }
    }

    public EmployeeResponseDto update(Long id, EmployeeRequestDto dto) {
        validateUpdateRequest(id, dto);
        Employee employee = EmployeeMapper.toEntity(dto);
        employee.setId(id);
        Employee updated = repository.update(employee)
                .orElseThrow(() -> new EmployeeIdException(id));
        return EmployeeMapper.toResponseDto(updated);
    }

    private void validateUpdateRequest(Long id, EmployeeRequestDto dto) {
        repository.findByEmail(dto.getEmail())
                .filter(emp -> !emp.getId().equals(id))
                .ifPresent(emp -> {
                    throw new EmailException(dto.getEmail());
                });
        if (dto.getPassword().length() < 6) {
            throw new PasswordException();
        }
    }

    public List<EmployeeResponseDto> getAll() {
        return repository.findAll().stream()
                .map(EmployeeMapper::toResponseDto)
                .toList();
    }

    public EmployeeResponseDto getById(Long id) {
        Employee employee = repository.findById(id)
                .orElseThrow(() -> new EmployeeIdException(id));
        return EmployeeMapper.toResponseDto(employee);
    }

    public void delete(Long id) {
        if (repository.deleteById(id).isEmpty()) {
            throw new EmployeeIdException(id);
        }
    }
}

