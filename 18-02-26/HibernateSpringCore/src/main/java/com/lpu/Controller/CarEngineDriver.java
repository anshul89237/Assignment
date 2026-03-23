package com.lpu.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

import com.lpu.Service.CarService;

@Component("controller")
public class CarEngineDriver {

	@Autowired
	private CarService service;
	
	public static void main(String[] args) {
		
		ApplicationContext context = new AnnotationConfigApplicationContext(MyConfig.class);
		CarEngineDriver ce = context.getBean("controller", CarEngineDriver.class);
		System.out.println(ce);
//		System.out.println(ce.service);
		
//		service.registerCar(101, "BMW");
	}
}
