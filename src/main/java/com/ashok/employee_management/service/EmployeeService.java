package com.ashok.employee_management.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ashok.employee_management.entity.Employee;
import com.ashok.employee_management.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository repo;

    // Add Employee
    public Employee addEmployee(Employee e) {
        return repo.save(e);
    }

    // Get All Employees
    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }

    // Delete Employee
    public String deleteEmployee(int id) {

        repo.deleteById(id);

        return "Employee Deleted Successfully";
    }

    // Update Employee
    public Employee updateEmployee(int id, Employee updatedEmployee) {

        Employee emp = repo.findById(id).orElse(null);

        if(emp != null) {

            emp.setName(updatedEmployee.getName());
            emp.setDepartment(updatedEmployee.getDepartment());
            emp.setSalary(updatedEmployee.getSalary());

            return repo.save(emp);
        }

        return null;
    }
}