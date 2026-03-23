package com.lpu.Hibernate_LifeCycle;

import com.lpu.Many_to_Many.Stu;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class HibernateLifecycle {

	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		// TRANSIENT
		Stu student = new Stu();		
		student.setId(13);
		student.setName("Ansh");
		student.setPhone(9824841829l);
		
		
		et.begin();
		em.persist(student);  // PERSISTENT
		student.setName("Mohan");	
		em.detach(student); // DETACHED STATE
//		em.merge(student); // DETACHED TO PERSISTENCE STATE
		em.remove(student); // REMOVED STATE 
		et.commit();
	}
}
