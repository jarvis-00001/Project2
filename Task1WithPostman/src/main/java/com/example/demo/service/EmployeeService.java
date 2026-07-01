package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.exception.EmployeeNotFoundException;
import com.example.demo.exception.InvalidDesignationException;
import com.example.demo.exception.InvalidPercentageException;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    // Create Employee
    public Employee save(Employee employee) {

        switch (employee.getDesignation()) {

        case "Programmer":
            employee.setSalary(25000);
            break;

        case "Manager":
            employee.setSalary(30000);
            break;

        case "Tester":
            employee.setSalary(20000);
            break;

        default:
        	throw new InvalidDesignationException("Invalid Designation");
        }

        return employeeRepository.save(employee);
    }

    // Display All Employees
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // Display Employee by ID
    public Employee getEmployeeById(int id) {

        return employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee Not Found"));
    }

    // Raise Salary
    public Employee raiseSalary(String name, double percentage) {

        if (percentage < 1 || percentage > 10) {
        	throw new InvalidPercentageException(
        	        "Percentage should be between 1 and 10");
        }

        Employee employee = employeeRepository.findByName(name);

        if (employee == null) {
            throw new EmployeeNotFoundException("Employee Not Found");
        }

        double increment = employee.getSalary() * percentage / 100;

        employee.setSalary(employee.getSalary() + increment);

        return employeeRepository.save(employee);
    }

    // Delete Employee
    public String deleteEmployee(int id) {

        Employee employee = employeeRepository.findById(id)
        		.orElseThrow(() ->
                new EmployeeNotFoundException("Employee Not Found"));

        employeeRepository.delete(employee);

        return "Employee Deleted Successfully";
    }

}