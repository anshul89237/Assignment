package com.lpu.DAO;

import org.springframework.stereotype.Component;

import com.lpu.Entity.Car;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

@Component
public class CarDAO {
	
	private EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
	
	public Car saveCar(Car c)
	{
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		et.begin();
		em.persist(c);
		et.commit();
		
		return c;
	}
	
	public Car findById(int id)
	{
		EntityManager em = emf.createEntityManager();
		
		Car c = em.find(Car.class, id);
		em.close();
		
		return c;
	}
	
	public void updateCarBrand(int id, String name)
	{
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Car c = em.find(Car.class, id);
		
		et.begin();
		if(c != null)
			c.setBrand(name);
		
		et.commit();
		em.close();
	}
	
	public void deleteCar(int id)
	{
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Car c = em.find(Car.class, id);
		
		et.begin();
		if(c != null)
			em.remove(c);
		et.commit();
		em.close();
	}
}
