package com.entelens.employee.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.entelens.employee.entity.Employee;
import com.entelens.employee.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public List<Employee> saveAll(List<Employee> employees) {
        return repo.saveAll(employees);
    }

    public List<Employee> getAll() {
        return repo.findAll();
    }
}
