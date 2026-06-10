package com.example.employee.domain.repository;

import com.example.employee.domain.model.Employee;
import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para la persistencia de empleados.
 */
public interface EmployeeRepository {
    List<Employee> findAll();
    Optional<Employee> findById(Long id);
    Employee save(Employee employee);
    List<Employee> saveAll(List<Employee> employees);
    void deleteById(Long id);
    List<Employee> findByNamePartial(String name);
}
