package com.example.springboot_restapi.dao;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.springboot_restapi.dto.Employee;
import com.example.springboot_restapi.repository.EmployeeRepository;

@Repository
public class EmployeeDao {

    @Autowired
    EmployeeRepository employeeRepository;

    public String insertEmployee(Employee employee) {
        employeeRepository.save(employee);
        return "data inserted";
    }

    public Optional<Employee> fetchById(int pk) {
        Optional<Employee> e = employeeRepository.findById(pk);
        return e;
    }
	}