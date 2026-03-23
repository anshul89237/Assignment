package com.lpu.Boot2.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.lpu.Boot2.Controller.EmployeeController;
import com.lpu.Boot2.DTO.EmployeeDto;
import com.lpu.Boot2.Entity.Employee;
import com.lpu.Boot2.Exception.EmployeeNotFoundException;
import com.lpu.Boot2.Repository.EmployeeRepository;

@Service
public class EmployeeService {

	@Autowired
	private EmployeeRepository repository;

	public Employee saveEmployee(Employee employee) {
		repository.save(employee);
		return employee;
	}

	public Employee findById(int id) {
		return repository.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee with id " + id + " not exist"));
	}

	public List<Employee> findAll() {
		return repository.findAll();
	}

	public void deleteById(int id) {
		if (repository.findById(id) != null)
			repository.deleteById(id);
		else
			throw new EmployeeNotFoundException("Employee with id " + id + " not exist");
	}
	
	public EmployeeDto saveEmployeeToDto(EmployeeDto dto)
	{
		Employee employee = dtoToEntity(dto);
		Employee emp = repository.save(employee);
		return entityToDTO(emp);
	}

	public EmployeeDto entityToDTO(Employee employee) {
		EmployeeDto dto = new EmployeeDto();
		dto.setName(employee.getName());
		dto.setPhone(employee.getPhone());
		dto.setEmail(employee.getEmail());
		dto.setAge(employee.getAge());
		
		return dto;
	}
	
	public Employee dtoToEntity(EmployeeDto dto)
	{
		Employee emp = new Employee();
		emp.setName(dto.getName());
		emp.setPhone(dto.getPhone());
		emp.setEmail(dto.getEmail());
		emp.setAge(dto.getAge());
		
		return emp;
	}
}
