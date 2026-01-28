package com.example.modul2.serviсe;

import com.example.modul2.dto.EmployeeRequestDto;
import com.example.modul2.dto.EmployeeResponseDto;
import com.example.modul2.mapper.EmployeeMapper;
import com.example.modul2.model.Employee;
import com.example.modul2.repository.EmployeeRepository;
import com.example.modul2.repository.EmployeeRepositoryImpl;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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
            throw new IllegalArgumentException("Email '" + dto.getEmail() + "' уже используется");
        }
        if (dto.getPassword().length() < 6) {
            throw new IllegalArgumentException("Пароль должен содержать минимум 6 символов");
        }
        if (!"MANAGER".equalsIgnoreCase(dto.getRole()) && !"ADMIN".equalsIgnoreCase(dto.getRole())) {
            throw new IllegalArgumentException("Роль должна быть MANAGER или ADMIN");
        }
    }

    public EmployeeResponseDto update(Long id, EmployeeRequestDto dto) {
        validateUpdateRequest(id, dto);
        Employee employee = EmployeeMapper.toEntity(dto);
        employee.setId(id);
        Employee updated = repository.update(employee)
                .orElseThrow(() -> new IllegalArgumentException("Сотрудник не найден: " + id));
        return EmployeeMapper.toResponseDto(updated);
    }

    private void validateUpdateRequest(Long id, EmployeeRequestDto dto) {
        repository.findByEmail(dto.getEmail())
                .filter(emp -> !emp.getId().equals(id))
                .ifPresent(emp -> {
                    throw new IllegalArgumentException("Email '" + dto.getEmail() + "' уже используется");
                });
        if (dto.getPassword().length() < 6) {
            throw new IllegalArgumentException("Пароль должен содержать минимум 6 символов");
        }
    }

    public List<EmployeeResponseDto> getAll() {
        return repository.findAll().stream()
                .map(EmployeeMapper::toResponseDto)
                .toList();
    }

    public EmployeeResponseDto getById(Long id) {
        Employee employee = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Сотрудник не найден: " + id));
        return EmployeeMapper.toResponseDto(employee);
    }

    public void delete(Long id) {
        if (repository.deleteById(id).isEmpty()) {
            throw new IllegalArgumentException("Сотрудник не найден: " + id);
        }
    }
}

