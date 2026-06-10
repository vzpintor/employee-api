package com.example.employee.infrastructure.adapter.in.rest;

import com.example.employee.application.dto.EmployeeDTO;
import com.example.employee.domain.model.Employee;
import com.example.employee.domain.repository.EmployeeRepository;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.security.TestSecurity;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Collections;
import java.util.Optional;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

@QuarkusTest
class EmployeeResourceTest {

    @InjectMock
    EmployeeRepository employeeRepository;

    @Test
    @TestSecurity(user = "admin", roles = "admin")
    void testGetEmployeeById() {
        Employee employee = Employee.builder()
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

        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

        given()
          .pathParam("id", 1)
          .when().get("/employees/{id}")
          .then()
             .statusCode(200)
             .body("firstName", is("John"));
    }

    @Test
    void testGetEmployeeById_Unauthorized() {
        given()
          .pathParam("id", 1)
          .when().get("/employees/{id}")
          .then()
             .statusCode(401);
    }
}
