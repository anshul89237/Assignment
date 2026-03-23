package com.lpu.Entity;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

//@Component
public class BeanLifeCycle {
	
	public BeanLifeCycle()
	{
		System.out.println("instantiation of Bean");
	}
	
	@PostConstruct
	public void init() // executes after DI phase
	{
		System.out.println("initialization");
	}
	
	public void useBean()
	{
		System.out.println("Bean is in use");
	}
	
	@PreDestroy
	public void destroy() // before bean destruction
	{
		System.out.println("clean up code,, DB connection close");
	}
}
