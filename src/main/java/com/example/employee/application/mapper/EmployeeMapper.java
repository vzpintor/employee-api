package com.example.employee.application.mapper;

import com.example.employee.application.dto.EmployeeDTO;
import com.example.employee.domain.model.Employee;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper para convertir entre Entidad y DTO.
 */
@ApplicationScoped
public class EmployeeMapper {

    public EmployeeDTO toDTO(Employee entity) {
        if (entity == null) return null;
        return EmployeeDTO.builder()
                .id(entity.getId())
                .firstName(entity.getFirstName())
                .middleName(entity.getMiddleName())
                .lastName(entity.getLastName())
                .secondLastName(entity.getSecondLastName())
                .age(entity.getAge())
                .gender(entity.getGender())
                .birthDate(entity.getBirthDate())
                .position(entity.getPosition())
                .createdAt(entity.getCreatedAt())
                .active(entity.getActive())
                .build();
    }

    public Employee toEntity(EmployeeDTO dto) {
        if (dto == null) return null;
        return Employee.builder()
                .id(dto.getId())
                .firstName(dto.getFirstName())
                .middleName(dto.getMiddleName())
                .lastName(dto.getLastName())
                .secondLastName(dto.getSecondLastName())
                .age(dto.getAge())
                .gender(dto.getGender())
                .birthDate(dto.getBirthDate())
                .position(dto.getPosition())
                .active(dto.getActive())
                .build();
    }

    public List<EmployeeDTO> toDTOList(List<Employee> entities) {
        return entities.stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<Employee> toEntityList(List<EmployeeDTO> dtos) {
        return dtos.stream().map(this::toEntity).collect(Collectors.toList());
    }
}
