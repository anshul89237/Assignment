package com.lpu.DAO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.lpu.Entity.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;

@Component
public class EmployeeDAO {
	
	@Autowired
	private EntityManagerFactory emf;
	
	public Employee registerEmployee(Employee employee)
	{
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		et.begin();
		em.persist(employee);
		et.commit();
		em.close();
		
		return employee;
	}
	
	public Employee findById(int id)
	{
		EntityManager em =  emf.createEntityManager();
		
		Employee emp = em.find(Employee.class, id);
		em.close();
		
		return emp;
	}
	
	public void updateEmp(Employee emp)
	{
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		et.begin();
		em.merge(emp);
		et.commit();
		em.close();
	}
	
	public void deleteEmp(int id)
	{
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Employee emp = em.find(Employee.class, id);
		
		et.begin();
		if(emp != null)
			em.remove(emp);
		et.commit();
		em.close();
	}
}
