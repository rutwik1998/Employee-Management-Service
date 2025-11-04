package com.poc.employee.employee;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository repository;

    @Override
    public Employee create(Employee e) { return repository.save(e); }

    @Override
    public Employee update(Long id, Employee e) {
        Employee existing = repository.findById(id).orElseThrow();
        if (e.getName() != null) existing.setName(e.getName());
        if (e.getRole() != null) existing.setRole(e.getRole());
        if (e.getChangedBy() != null) existing.setChangedBy(e.getChangedBy());
        return repository.save(existing);
    }

    @Override
    public Employee getById(Long id) { return repository.findById(id).orElseThrow(); }

    @Override
    public List<Employee> getAll() { return repository.findAll(); }

    @Override
    public void deleteById(Long id) { repository.deleteById(id); }
}


