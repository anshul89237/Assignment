package com.lpu.Controller;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.lpu.Entity.BeanLifeCycle;

public class BeanLifeCycleDriver {

	public static void main(String[] args) {
		
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(MyConfig.class);
		
		BeanLifeCycle bean = context.getBean(BeanLifeCycle.class);
		bean.useBean();
		
		context.close();
	}
}
