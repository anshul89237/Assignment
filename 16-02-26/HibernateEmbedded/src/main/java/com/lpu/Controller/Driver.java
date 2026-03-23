package com.lpu.Controller;

import java.util.Arrays;

import com.lpu.Entity.Address;
import com.lpu.Entity.Student;
import com.lpu.Entity.StudentID;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Student s1 = new Student();
		s1.setStudentId(new StudentID(8923772739l, "anshul123@gmail.com"));
		s1.setName("Ansh");
		s1.setAge(21);
		s1.setSubjects(Arrays.asList("Java", "SQL"));
		
		Address a1 = new Address();
		a1.setCity("Etawah");
		a1.setPincode("206001");
		a1.setHouseNumber(219);
		s1.setAddress(a1);
		
		Student s2 = new Student();
		s2.setStudentId(new StudentID(8923812940l, "raju123@gmail.com"));
		s2.setName("Raju");
		s2.setAge(20);
		s2.setSubjects(Arrays.asList("C++", "SQL"));
		
		Address a2 = new Address();
		a2.setCity("Jalandhar");
		a2.setPincode("140041");
		a2.setHouseNumber(110);
		s2.setAddress(a2);
		
		et.begin();
		em.persist(s1);
		em.persist(s2);
		et.commit();
	}

}
