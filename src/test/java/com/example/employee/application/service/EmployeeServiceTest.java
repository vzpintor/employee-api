package com.example.employee.application.service;

import com.example.employee.application.dto.EmployeeDTO;
import com.example.employee.application.mapper.EmployeeMapper;
import com.example.employee.domain.exception.EmployeeNotFoundException;
import com.example.employee.domain.model.Employee;
import com.example.employee.domain.repository.EmployeeRepository;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@QuarkusTest
class EmployeeServiceTest {

    @Inject
    EmployeeService employeeService;

    @InjectMock
    EmployeeRepository employeeRepository;

    private Employee employee;
    private EmployeeDTO employeeDTO;

    @BeforeEach
    void setUp() {
        employee = Employee.builder()
                .id(1L)
                .firstName("John")
                .lastName("Doe")
                .secondLastName("Smith")
                .age(30)
                .gender("M")
                .birthDate(LocalDate.of(1994, 1, 1))
                .position("Developer")
                .active(true)
                .build();

        employeeDTO = EmployeeDTO.builder()
                .firstName("John")
                .lastName("Doe")
                .secondLastName("Smith")
                .age(30)
                .gender("M")
                .birthDate(LocalDate.of(1994, 1, 1))
                .position("Developer")
                .active(true)
                .build();
    }

    @Test
    void testGetEmployeeById_Success() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

        EmployeeDTO result = employeeService.getEmployeeById(1L);

        assertNotNull(result);
        assertEquals("John", result.getFirstName());
        verify(employeeRepository, times(1)).findById(1L);
    }

    @Test
    void testGetEmployeeById_NotFound() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(EmployeeNotFoundException.class, () -> employeeService.getEmployeeById(1L));
    }

    @Test
    void testCreateEmployees() {
        when(employeeRepository.saveAll(anyList())).thenReturn(Collections.singletonList(employee));

        List<EmployeeDTO> result = employeeService.createEmployees(Collections.singletonList(employeeDTO));

        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
        assertEquals("John", result.get(0).getFirstName());
    }
}
