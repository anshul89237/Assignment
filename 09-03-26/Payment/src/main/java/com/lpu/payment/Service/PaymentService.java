package com.lpu.payment.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lpu.payment.Entity.Payment;
import com.lpu.payment.Repository.PaymentRepository;

@Service
public class PaymentService {

	@Autowired
	private PaymentRepository repository;
	
	public Payment savePayment(Payment payment)
	{
		return repository.save(payment);
	}
	
	public Payment findById(int id)
	{
		return repository.findById(id).orElse(null);
	}
	
	public List<Payment> findAll()
	{
		return repository.findAll();
	}
}
