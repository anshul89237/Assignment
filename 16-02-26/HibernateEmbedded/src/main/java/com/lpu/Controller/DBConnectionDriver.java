package com.lpu.Controller;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.lpu.Entity.DBConnection;

public class DBConnectionDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(MyConfig.class);
		
		DBConnection conn = context.getBean(DBConnection.class);
		conn.fetchData();
		context.close();	
	}
}
