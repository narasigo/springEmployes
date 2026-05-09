package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;

@Service
public interface EmployeeService {
	public void register(Employee employee);

	boolean login(Employee employee);

	List<Employee> getAllEmployee();

	String updateEmployee(Integer code, Employee employee);
	String deleteEmployee(Integer code);
	Employee getEmployeeById(Integer code);

}
