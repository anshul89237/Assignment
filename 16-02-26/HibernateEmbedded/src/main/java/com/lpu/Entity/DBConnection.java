package com.lpu.Entity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

import java.sql.Connection;
import jakarta.annotation.PreDestroy;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

@Component
public class DBConnection {

	@Autowired
	EntityManagerFactory emf;
	
	public DBConnection()
	{
		System.out.println("Bean Object Created phase 1");
	}
	
	@PostConstruct
	public void init()
	{
		emf = Persistence.createEntityManagerFactory("dev");
		System.out.println("initialization phase 2");
	}
	
	public void fetchData()
	{
		EntityManager em = emf.createEntityManager();
		College c = em.find(College.class, 111);
		System.out.println(c.getName());
		System.out.println("use bean object phase 3");
	}
	
	@PreDestroy
	public void destroy()
	{
		emf.close();
		System.out.println("DB connection closed phase 4");
	}
}
