package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employee")
@Validated
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // Create Employee
    @PostMapping
    public Employee createEmployee(@Valid @RequestBody Employee employee) {

        return employeeService.save(employee);
    }

    // Display All Employees
    @GetMapping
    public List<Employee> getAllEmployees() {

        return employeeService.getAllEmployees();
    }

    // Display Employee By ID
    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable int id) {

        return employeeService.getEmployeeById(id);
    }

    // Raise Salary
    @PutMapping("/raise")
    public Employee raiseSalary(@RequestParam String name,
                                @RequestParam double percentage) {

        return employeeService.raiseSalary(name, percentage);
    }

    // Delete Employee
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {

        return employeeService.deleteEmployee(id);
    }

}