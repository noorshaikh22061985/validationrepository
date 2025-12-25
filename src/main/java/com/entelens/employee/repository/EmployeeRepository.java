package com.entelens.employee.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entelens.employee.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
