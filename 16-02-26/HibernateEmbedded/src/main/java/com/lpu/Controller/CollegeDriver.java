package com.lpu.Controller;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.lpu.Entity.College;
import com.lpu.Service.CollegeService;

public class CollegeDriver {

	public static void main(String[] args) {
		
		ApplicationContext context = new AnnotationConfigApplicationContext(MyConfig.class);
		
		CollegeService service = context.getBean(CollegeService.class);
		
		College c1 = new College();
		c1.setId(111);
		c1.setName("LPU");
		service.registerCollege(c1);
	}
}
