package com.example.employee.infrastructure.adapter.in.rest;

import com.example.employee.application.dto.EmployeeDTO;
import com.example.employee.application.service.EmployeeService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.annotation.security.RolesAllowed;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.List;

/**
 * Recurso REST para la gestión de empleados.
 */
@Path("/employees")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Employee API", description = "Operaciones para la gestión de empleados")
@RolesAllowed("admin")
public class EmployeeResource {

    @Inject
    EmployeeService employeeService;

    @GET
    @Operation(summary = "Listar todos los empleados")
    public Response getAllEmployees() {
        return Response.ok(employeeService.getAllEmployees()).build();
    }

    @GET
    @Path("/{id}")
    @Operation(summary = "Obtener un empleado por ID")
    public Response getEmployeeById(@PathParam("id") Long id) {
        return Response.ok(employeeService.getEmployeeById(id)).build();
    }

    @POST
    @Operation(summary = "Crear uno o varios empleados")
    public Response createEmployees(@Valid List<EmployeeDTO> employeeDTOs) {
        List<EmployeeDTO> created = employeeService.createEmployees(employeeDTOs);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    @PUT
    @Path("/{id}")
    @Operation(summary = "Actualizar un empleado")
    public Response updateEmployee(@PathParam("id") Long id, @Valid EmployeeDTO employeeDTO) {
        return Response.ok(employeeService.updateEmployee(id, employeeDTO)).build();
    }

    @DELETE
    @Path("/{id}")
    @Operation(summary = "Eliminar un empleado")
    public Response deleteEmployee(@PathParam("id") Long id) {
        employeeService.deleteEmployee(id);
        return Response.noContent().build();
    }

    @GET
    @Path("/search")
    @Operation(summary = "Buscar empleados por nombre")
    public Response searchEmployeesByName(@QueryParam("name") String name) {
        return Response.ok(employeeService.searchEmployeesByName(name)).build();
    }
}
