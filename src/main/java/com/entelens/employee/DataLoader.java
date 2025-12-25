package com.entelens.employee;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.entelens.employee.entity.Employee;
import com.entelens.employee.repository.EmployeeRepository;

@Component
public class DataLoader implements CommandLineRunner {
    private final EmployeeRepository repo;

    public DataLoader(EmployeeRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {
        repo.save(new Employee("EMP123456", "Jak", "Middle", "Anderson", 50000.0, false));
        repo.save(new Employee("EMP123457", "Jill", "Marie", "Smith", 60000.0, true));
    }
}
