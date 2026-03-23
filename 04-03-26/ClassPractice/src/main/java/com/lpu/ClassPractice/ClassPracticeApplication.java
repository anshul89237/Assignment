package com.lpu.ClassPractice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class ClassPracticeApplication {

	public static void main(String[] args) {
		SpringApplication.run(ClassPracticeApplication.class, args);
	}

}
