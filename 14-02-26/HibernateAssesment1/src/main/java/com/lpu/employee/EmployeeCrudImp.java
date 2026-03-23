package com.lpu.employee;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class EmployeeCrudImp implements EmployeeCRUD{

	EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
	EntityManager em = emf.createEntityManager();
	EntityTransaction et = em.getTransaction();
		
	@Override
	public void saveEmployee(Employee e) {
		et.begin();
		em.persist(e);
		et.commit();
	}

	@Override
	public void updateEmployeeName(int id, String name) {
		Employee e = em.find(Employee.class, id);

		if(e != null)
		{
		    et.begin();
		    e.setName(name);
		    et.commit();
		}
		else
		    System.out.println("Employee not found");
		
	}

	@Override
	public void updateEmployeePhone(int id, long phone) {
		Employee e = em.find(Employee.class, id);
		
		if(e != null)
		{		
			e.setPhone(phone);
		
			et.begin();
			em.merge(e);
			et.commit();
		}
		else
			System.out.println("Employee not found");
		
	}

	@Override
	public void deleteEmployee(int id) {
		Employee e = em.find(Employee.class, id);
		
		if(e != null)
		{	
			et.begin();
			em.remove(e);
			et.commit();
		}
		else 
			System.out.println("Employee not found");
		
	}

	@Override
	public void findEmployee(int id) {
		Employee e = em.find(Employee.class, id);
		System.out.print(e.getId() + " ");
		System.out.print(e.getName() + " ");
		System.out.print(e.getSal() + " ");
		System.out.print(e.getPhone() + " ");
		
	}

	@Override
	public void findAllEmployee() {
		Query query = em.createQuery("select e from Employee e");
		List<Employee> list = query.getResultList();
		
		for(Employee e : list)
		{
			System.out.print(e.getId() + " ");
			System.out.print(e.getName() + " ");
			System.out.print(e.getSal() + " ");
			System.out.print(e.getPhone() + " ");
			System.out.println();
		}
	}
	
}
