package com.lpu.employee;

public interface EmployeeCRUD {
	void saveEmployee(Employee e);
	void updateEmployeeName(int id, String name);
	void updateEmployeePhone(int id, long phone);
	void deleteEmployee(int id);
	void findEmployee(int id);
	void findAllEmployee();
}
