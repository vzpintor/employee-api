package com.example.employee.application.service;

import com.example.employee.application.dto.EmployeeDTO;
import java.util.List;

/**
 * Interfaz de servicio de aplicación (Caso de Uso).
 */
public interface EmployeeService {
    List<EmployeeDTO> getAllEmployees();
    EmployeeDTO getEmployeeById(Long id);
    List<EmployeeDTO> createEmployees(List<EmployeeDTO> employeeDTOs);
    EmployeeDTO updateEmployee(Long id, EmployeeDTO employeeDTO);
    void deleteEmployee(Long id);
    List<EmployeeDTO> searchEmployeesByName(String name);
}
