package com.lpu.Boot2.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student {
	
	@Id
	
	private int id;
	private String name;
}
