package com.lpu.Boot2.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.Boot2.Entity.Employee;
import com.lpu.Boot2.Service.EmployeeServiceCache;

@RestController
public class EmployeeControllerCache {
	
	@Autowired
	private EmployeeServiceCache service;
	
	@GetMapping("/emp/{id}")
	public Employee getEmployee(@PathVariable int id)
	{
		return service.getEmployee(id);
	}
	
	@PostMapping("/emp")
	private ResponseEntity<Employee> saveEmployee(@RequestBody Employee employee)
	{
		return ResponseEntity.status(HttpStatus.CREATED).body(service.addEmployee(employee));
	}
}
