package com.lpu.users.Entity;

public class Payment {

	private int id;
	private String paymentMethod;
	private double price;

	public Payment() {

	}

	public int getId() {
		return id;
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

}
