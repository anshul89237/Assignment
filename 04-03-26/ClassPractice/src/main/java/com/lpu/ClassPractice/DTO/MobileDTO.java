package com.lpu.ClassPractice.DTO;

import java.io.Serializable;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class MobileDTO implements Serializable{

	private int id;
	
	@NotBlank(message = "BrandName must not be blank")
	private String brandName;
	
	@NotBlank(message = "ModelName must not be blank")
	private String modelName;
	
	@Min(value = 10000, message = "Price must be greater than 10000")
	private double price;
	
	@Min(value = 8, message = "Ram should be greater than 8GB")
	private int ram;
	
	@Min(value = 128, message = "Storage must be greater than 128GB")
	private int storage;
	
	@NotBlank(message = "Color must not be empty")
	private String color;

	public MobileDTO()
	{
		
	}
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getBrandName() {
		return brandName;
	}

	public void setBrandName(String brandName) {
		this.brandName = brandName;
	}

	public String getModelName() {
		return modelName;
	}

	public void setModelName(String modelName) {
		this.modelName = modelName;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getRam() {
		return ram;
	}

	public void setRam(int ram) {
		this.ram = ram;
	}

	public int getStorage() {
		return storage;
	}

	public void setStorage(int storage) {
		this.storage = storage;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}
}
