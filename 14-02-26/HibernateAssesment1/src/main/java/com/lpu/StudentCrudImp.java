package com.lpu;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class StudentCrudImp implements StudentCRUD {
		
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
	EntityManager em = emf.createEntityManager();
	EntityTransaction et = em.getTransaction();
	
	@Override
	public void saveStudent(Student s)
	{
		et.begin();
		em.persist(s);
		et.commit();
	}
	
	@Override
	public void updateStudentName(int id, String name)
	{
		Student s = em.find(Student.class, id);

		if(s != null)
		{
		    et.begin();
		    s.setName(name);
		    et.commit();
		}
		else
		    System.out.println("Student not found");
	}

	@Override
	public void updateStudentPhone(int id, long phone) {
		Student s = em.find(Student.class, id);
		
		if(s != null)
		{		
			s.setPhone(phone);
		
			et.begin();
			em.merge(s);
			et.commit();
		}
		else
			System.out.println("Student not found");
	}

	@Override
	public void deleteStudent(int id) {
		Student s = em.find(Student.class, id);
		
		if(s != null)
		{	
			et.begin();
			em.remove(s);
			et.commit();
		}
		else 
			System.out.println("Student not found");
	}

	@Override
	public void findStudent(int id) {
		Student s = em.find(Student.class, id);
		System.out.print(s.getId() + " ");
		System.out.print(s.getName() + " ");
		System.out.print(s.getPhone() + " ");
	}
	
	@Override
	public void findAllStudent()
	{
		Query query = em.createQuery("select s from Student s");
		List<Student> list = query.getResultList();
		
		for(Student s : list)
		{
			System.out.print(s.getId() + " ");
			System.out.print(s.getName() + " ");
			System.out.print(s.getPhone() + " ");
			System.out.println();
		}
	}
	
}
