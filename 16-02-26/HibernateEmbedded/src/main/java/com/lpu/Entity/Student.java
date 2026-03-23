package com.lpu.Entity;

import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {
	
//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	@EmbeddedId // composite key
	private StudentID studentId;
	private String name;
	private int age;
	
	@ElementCollection
	private List<String> subjects;
	
	@Embedded
	private Address address;

//	public int getId() {
//		return id;
//	}
//
//	public void setId(int id) {
//		this.id = id;
//	}
	
	public Student()
	{
		super();
	}
	
	public StudentID getStudentId() {
		return studentId;
	}

	public void setStudentId(StudentID studentId) {
		this.studentId = studentId;
	}

	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int rollno) {
		this.age = rollno;
	}

	public List<String> getSubjects() {
		return subjects;
	}

	public void setSubjects(List<String> subjects) {
		this.subjects = subjects;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}
}
