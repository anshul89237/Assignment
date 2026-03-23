package com.lpu.Boot2.Service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.lpu.Boot2.Entity.Employee;
import com.lpu.Boot2.Exception.EmployeeNotFoundException;
import com.lpu.Boot2.Repository.EmployeeRepository;

@Service
public class EmployeeServiceCache {

	@Autowired
	private EmployeeRepository repository;

	@Cacheable(value = "employee", key = "#id")
	public Employee getEmployee(int id)
	{
		System.err.println("Fetch from DB");
		return repository.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
	}
	
	// used when we want to update or delete employee, update cache
	@CachePut(value = "employee", key = "#result.id")
	public Employee addEmployee(Employee employee)
	{
		return repository.save(employee);
	}
	
	@CachePut(value = "employee", key = "#id")
	public Employee updateEmployee(int id, Employee employee)
	{
		Employee exist = getEmployee(id);
		exist.setName(employee.getName());
		exist.setAge(employee.getAge());
		
		return repository.save(exist);
	}
	
	
	@CacheEvict(value = "employee", key = "#id")
	public void deleteEmployee(int id)
	{
		repository.deleteById(id);
		System.out.println("Deleted employee");
	}
}
