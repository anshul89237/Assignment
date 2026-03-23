package com.lpu.DAO;

import com.lpu.Entity.Engine;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class EngineDAO {
	
	private EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
	
	public Engine saveEngine(Engine e)
	{
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		et.begin();
		em.persist(e);
		et.commit();
		
		return e;
	}
	
	public Engine updateEngineCC(int id, String cc)
	{
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Engine e = em.find(Engine.class, id);
		
		et.begin();
		if(e != null)
			e.setCc(cc);
		em.merge(e);
		et.commit();
		
		return e;
	}
	
	public void deleteEngine(int id)
	{
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Engine e = em.find(Engine.class, id);
		
		et.begin();
		if(e != null)
			em.refresh(e);
		et.commit();
		em.close();
	}
	
	public void findEngine(int id)
	{
		EntityManager em = emf.createEntityManager();
		
		Engine e = em.find(Engine.class, id);
		
		if(e != null)
			System.out.println(e.getId() + " " + e.getCc());
	}
}
