package com.example.employee.infrastructure.exception;

import com.example.employee.domain.exception.EmployeeNotFoundException;
import io.quarkus.runtime.annotations.RegisterForReflection;
import jakarta.ws.rs.core.Response;
import org.jboss.resteasy.reactive.RestResponse;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;

import java.time.LocalDateTime;

/**
 * Mapeador global de excepciones para la API.
 */
public class GlobalExceptionMapper {

    @RegisterForReflection
    public record ErrorResponse(String message, int status, LocalDateTime timestamp) {}

    @ServerExceptionMapper
    public RestResponse<ErrorResponse> mapEmployeeNotFound(EmployeeNotFoundException ex) {
        ErrorResponse error = new ErrorResponse(
                ex.getMessage(),
                Response.Status.NOT_FOUND.getStatusCode(),
                LocalDateTime.now()
        );
        return RestResponse.status(Response.Status.NOT_FOUND, error);
    }

    @ServerExceptionMapper
    public RestResponse<ErrorResponse> mapGenericException(Exception ex) {
        ErrorResponse error = new ErrorResponse(
                "Ocurrió un error inesperado: " + ex.getMessage(),
                Response.Status.INTERNAL_SERVER_ERROR.getStatusCode(),
                LocalDateTime.now()
        );
        return RestResponse.status(Response.Status.INTERNAL_SERVER_ERROR, error);
    }
}
