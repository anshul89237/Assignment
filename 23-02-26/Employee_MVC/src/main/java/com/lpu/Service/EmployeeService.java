package com.lpu.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.lpu.DAO.EmployeeDAO;
import com.lpu.Entity.Employee;

@Component
public class EmployeeService {
	
	@Autowired
	private EmployeeDAO dao;
	
	public Employee registerEmployee(Employee employee)
	{
		dao.registerEmployee(employee);	
		return employee;
	}
	
	public Employee fetchByID(int id)
	{
		return dao.findById(id);
	}
	
	public void updateEmployee(Employee emp)
	{
		dao.updateEmp(emp);
	}
	
	public void deleteEmployee(int id)
	{
		dao.deleteEmp(id);
	}
}
