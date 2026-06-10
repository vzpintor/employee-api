package com.example.employee.domain.exception;

/**
 * Excepción lanzada cuando no se encuentra un empleado.
 */
public class EmployeeNotFoundException extends RuntimeException {
    public EmployeeNotFoundException(String message) {
        super(message);
    }
}
