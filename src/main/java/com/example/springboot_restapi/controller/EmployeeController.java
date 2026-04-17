package com.example.springboot_restapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.springboot_restapi.dto.Employee;
import com.example.springboot_restapi.service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;

    @PostMapping
    public String insertEmployee(@RequestBody Employee employee) {
        System.out.println(employee);
        return employeeService.insertEmployee(employee);
    }

    @GetMapping("/id")
    public Employee fetchById(@RequestParam int pk) {
        return employeeService.fetchById(pk);
    }

    @PutMapping("/")
    public Employee update(@RequestBody Employee employee) {
        return employeeService.update(employee);
    }

    @DeleteMapping("/")
    public String delete() {
        return "Employee deleted";
    }
}