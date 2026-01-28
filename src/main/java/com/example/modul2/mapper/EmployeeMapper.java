package com.example.modul2.mapper;

import com.example.modul2.dto.EmployeeRequestDto;
import com.example.modul2.dto.EmployeeResponseDto;
import com.example.modul2.model.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {
    public static Employee toEntity(EmployeeRequestDto dto) {

        Employee employee = new Employee();
        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setEmail(dto.getEmail());
        employee.setPassword(dto.getPassword());
        employee.setRole(dto.getRole());
        return employee;
    }


    public static EmployeeResponseDto toResponseDto(Employee employee){
        EmployeeResponseDto dto = new EmployeeResponseDto();
        dto.setId(employee.getId());
        dto.setFirstName(employee.getFirstName());
        dto.setLastName(employee.getLastName());
        dto.setEmail(employee.getEmail());
        dto.setRole(employee.getRole());
        return dto;

    }


}
