package com.example.demo.controler;

import com.example.demo.service.EmployeeService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employee;
import com.example.demo.serviceimpl.EmployeeServiceImpl;

@Controller
@RestController
public class EmployeeControler {
	private final EmployeeService employeeService;
	@Autowired
	EmployeeServiceImpl employeeServiceImpl;

	EmployeeControler(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}

	@PostMapping("/employeeregister")
	public String register(@RequestBody Employee employee) {
		System.out.println("controler hit");
		employeeServiceImpl.register(employee);
		return "employee register";
	}

	@PostMapping("/employeelogin")
	public String login(@RequestBody Employee employee) {
		if (employeeService.login(employee)) {
			return "login sucessfull";
		} else {
			return "invalid user";
		}
	}

	@GetMapping("/getallemployee")
	public List<Employee> findAll() {
		return employeeService.getAllEmployee();
	}

	@PostMapping("/updatemployee/{code}")
	public String update(@PathVariable Integer code, @RequestBody Employee employee) {
		return employeeService.updateEmployee(code, employee);
	}
	@DeleteMapping("/deleteemployee/{code}")
	public String delete(@PathVariable Integer code) {
		return employeeService.deleteEmployee(code);
	}
	@GetMapping("/get/{code}")
	public Employee getEmployee(@PathVariable Integer code) {

	    return employeeService.getEmployeeById(code);
	}
}
