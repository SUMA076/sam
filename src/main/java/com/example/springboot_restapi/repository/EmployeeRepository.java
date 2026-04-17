package com.example.springboot_restapi.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springboot_restapi.dto.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	List<Employee> findAllByName(String name);
	Optional<Employee> findByName(String name);
}
