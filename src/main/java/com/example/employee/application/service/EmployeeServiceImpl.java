package com.example.employee.application.service;

import com.example.employee.application.dto.EmployeeDTO;
import com.example.employee.application.mapper.EmployeeMapper;
import com.example.employee.domain.exception.EmployeeNotFoundException;
import com.example.employee.domain.model.Employee;
import com.example.employee.domain.repository.EmployeeRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

/**
 * Implementación de los casos de uso de Empleado.
 */
@ApplicationScoped
public class EmployeeServiceImpl implements EmployeeService {

    @Inject
    EmployeeRepository employeeRepository;

    @Inject
    EmployeeMapper employeeMapper;

    @Override
    public List<EmployeeDTO> getAllEmployees() {
        return employeeMapper.toDTOList(employeeRepository.findAll());
    }

    @Override
    public EmployeeDTO getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .map(employeeMapper::toDTO)
                .orElseThrow(() -> new EmployeeNotFoundException("Empleado no encontrado con ID: " + id));
    }

    @Override
    @Transactional
    public List<EmployeeDTO> createEmployees(List<EmployeeDTO> employeeDTOs) {
        List<Employee> entities = employeeMapper.toEntityList(employeeDTOs);
        List<Employee> savedEntities = employeeRepository.saveAll(entities);
        return employeeMapper.toDTOList(savedEntities);
    }

    @Override
    @Transactional
    public EmployeeDTO updateEmployee(Long id, EmployeeDTO employeeDTO) {
        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Empleado no encontrado con ID: " + id));

        // Actualización parcial o total
        if (employeeDTO.getFirstName() != null) existingEmployee.setFirstName(employeeDTO.getFirstName());
        if (employeeDTO.getMiddleName() != null) existingEmployee.setMiddleName(employeeDTO.getMiddleName());
        if (employeeDTO.getLastName() != null) existingEmployee.setLastName(employeeDTO.getLastName());
        if (employeeDTO.getSecondLastName() != null) existingEmployee.setSecondLastName(employeeDTO.getSecondLastName());
        if (employeeDTO.getAge() != null) existingEmployee.setAge(employeeDTO.getAge());
        if (employeeDTO.getGender() != null) existingEmployee.setGender(employeeDTO.getGender());
        if (employeeDTO.getBirthDate() != null) existingEmployee.setBirthDate(employeeDTO.getBirthDate());
        if (employeeDTO.getPosition() != null) existingEmployee.setPosition(employeeDTO.getPosition());
        if (employeeDTO.getActive() != null) existingEmployee.setActive(employeeDTO.getActive());

        return employeeMapper.toDTO(employeeRepository.save(existingEmployee));
    }

    @Override
    @Transactional
    public void deleteEmployee(Long id) {
        if (employeeRepository.findById(id).isEmpty()) {
            throw new EmployeeNotFoundException("Empleado no encontrado con ID: " + id);
        }
        employeeRepository.deleteById(id);
    }

    @Override
    public List<EmployeeDTO> searchEmployeesByName(String name) {
        return employeeMapper.toDTOList(employeeRepository.findByNamePartial(name));
    }
}
