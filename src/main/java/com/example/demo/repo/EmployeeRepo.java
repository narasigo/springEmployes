package com.example.demo.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Employee;
import java.util.List;


@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Integer> {
	  Optional<Employee> findByName(String name);
}
