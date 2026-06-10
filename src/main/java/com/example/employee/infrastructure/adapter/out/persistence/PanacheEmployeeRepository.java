package com.example.employee.infrastructure.adapter.out.persistence;

import com.example.employee.domain.model.Employee;
import com.example.employee.domain.repository.EmployeeRepository;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;
import java.util.Optional;

/**
 * Adaptador de persistencia que implementa el puerto de salida.
 * Utiliza un repositorio interno de Panache para desacoplar el dominio del framework.
 */
@ApplicationScoped
public class PanacheEmployeeRepository implements EmployeeRepository {

    @ApplicationScoped
    public static class InternalPanacheRepository implements PanacheRepository<Employee> {
    }

    private final InternalPanacheRepository repository;

    public PanacheEmployeeRepository(InternalPanacheRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Employee> findAll() {
        return repository.listAll();
    }

    @Override
    public Optional<Employee> findById(Long id) {
        return repository.findByIdOptional(id);
    }

    @Override
    public Employee save(Employee employee) {
        repository.persist(employee);
        return employee;
    }

    @Override
    public List<Employee> saveAll(List<Employee> employees) {
        repository.persist(employees);
        return employees;
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<Employee> findByNamePartial(String name) {
        return repository.find("firstName like ?1 or middleName like ?1 or lastName like ?1 or secondLastName like ?1", 
                    "%" + name + "%").list();
    }
}
