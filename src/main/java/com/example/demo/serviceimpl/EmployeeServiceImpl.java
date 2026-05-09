package com.example.demo.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.repo.EmployeeRepo;
import com.example.demo.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	@Autowired
	EmployeeRepo employeeRepo;

	@Override
	public void register(Employee employee) {
		System.out.println("Service hit");
		employeeRepo.save(employee);

	}

	@Override
	public boolean login(Employee employee) {
		Optional<Employee> dbEmployee = employeeRepo.findByName(employee.getName());
		if (dbEmployee.isPresent() && dbEmployee.get().getPassword().equals(employee.getPassword())) {
			return true;
		}
		return false;
	}

	@Override
	public List<Employee> getAllEmployee() {
		return employeeRepo.findAll();

	}

	@Override
	public String updateEmployee(Integer code, Employee employee) {
		Optional<Employee> existingEmployee = employeeRepo.findById(code);
		if (existingEmployee.isPresent()) {
			Employee e = existingEmployee.get();
			e.setName(employee.getName());
			e.setSalary(employee.getSalary());
			e.setPassword(employee.getPassword());
			employeeRepo.save(e);
			return "user updated sucessfuly";
		}
		return "user not found";
	}

	@Override
	public String deleteEmployee(Integer code) {
		if(employeeRepo.existsById(code)) {
			employeeRepo.deleteById(code);
			return "user deleted sucessfully";
		}
		return "user not found";
	}

	@Override
	public Employee getEmployeeById(Integer code) {
		Optional<Employee> employee = employeeRepo.findById(code);

	    if(employee.isPresent()) {
	        return employee.get();
	    }

	    return null;
	}

}
