package com.lpu.Boot2.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class EmployeeDto {

	@NotBlank(message = "name should not be blank")
	private String name;
	
	@Pattern(regexp = "^[0-9]{10}$")
	private String phone;
	
	@Email(message = "email should be valid")
	private String email;
	
	@Min(value = 18, message = "Age must be greater than 18")
	@Max(value = 40, message = "Age must be below than 40")
	private int age;

	public EmployeeDto() {

	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}
}
