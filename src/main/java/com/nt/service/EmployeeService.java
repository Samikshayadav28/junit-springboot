package com.nt.service;


import java.util.List;
import com.nt.entity.Employee;

public interface EmployeeService {

    Employee save(Employee emp);

    List<Employee> getAll();

    Employee getById(int id);

    Employee update(int id, Employee emp);

    void delete(int id);
}