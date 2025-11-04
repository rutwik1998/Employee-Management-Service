package com.poc.employee.employee;

import java.util.List;

public interface EmployeeService {
    Employee create(Employee e);
    Employee update(Long id, Employee e);
    Employee getById(Long id);
    List<Employee> getAll();
    void deleteById(Long id);
}


