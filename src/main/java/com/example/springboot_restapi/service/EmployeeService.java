package com.example.springboot_restapi.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.springboot_restapi.dao.EmployeeDao;
import com.example.springboot_restapi.dto.Employee;

@Service
public class EmployeeService {

    @Autowired
    EmployeeDao employeeDao;

    public String insertEmployee(Employee employee) {
        return employeeDao.insertEmployee(employee);
    }

    public Employee fetchById(int pk) {
        Optional<Employee> employee = employeeDao.fetchById(pk);

        if (employee.isPresent()) {
            return employee.get();
        } else {
            return null;
        }
    }
	}

