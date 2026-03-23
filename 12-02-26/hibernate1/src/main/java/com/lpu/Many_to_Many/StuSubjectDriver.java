package com.lpu.Many_to_Many;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class StuSubjectDriver {

	public static void main(String[] args) {
//		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
//		EntityManager em = emf.createEntityManager();
//		EntityTransaction et = em.getTransaction();
		
//		Subject sub1 = new Subject(101, "Java", "Ravi");
//		Subject sub2 = new Subject(102, "SQL", "Vaishnav");
//		
//		List<Subject> subjects = Arrays.asList(sub1, sub2);
//		
//		Stu s1 = new Stu(10, "Anshul", 8983828193l, subjects);
//		Stu s2 = new Stu(11, "Raju", 9832123448l, subjects);
//		
//		et.begin();
//		em.persist(sub1);
//		em.persist(sub2);
//		em.persist(s1);
//		em.persist(s2);
//		et.commit();
		
		
		// CHECKING CACHE BY FETCHING 10 3 TIMES IT WILL ONLY WRITE ONE TIME SELECT QUERY 2nd TIME IT WILL FETCH DATA FROM CACHE
		
//		Stu s1 = em.find(Stu.class, 10);
//		System.out.print(s1.getId() + " ");
//		System.out.print(s1.getName() + " ");
//		System.out.print(s1.getPhone() + " ");
//		System.out.println();
//		
//		Stu s2 = em.find(Stu.class, 10);
//		System.out.print(s2.getId() + " ");
//		System.out.print(s2.getName() + " ");
//		System.out.print(s2.getPhone() + " ");
//		System.out.println();
//		
//		Stu s3 = em.find(Stu.class, 10);
//		System.out.print(s3.getId() + " ");
//		System.out.print(s3.getName() + " ");
//		System.out.print(s3.getPhone() + " ");
//		System.out.println();
		
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
	}
}
