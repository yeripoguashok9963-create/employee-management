package com.ashok.employee_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ashok.employee_management.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}