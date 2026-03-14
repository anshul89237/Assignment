package com.lpu.payment.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.payment.Entity.Payment;
import com.lpu.payment.Service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {
	
	@Autowired
	private PaymentService service;
	
	@PostMapping("/save")
	public Payment savePayment(@RequestBody Payment payment)
	{
		return service.savePayment(payment);
	}
	
	@GetMapping("/find/{id}")
	public Payment findById(@PathVariable int id)
	{
		return service.findById(id);
	}
	
	@GetMapping("/findAll")
	public List<Payment> findAll()
	{
		return service.findAll();
	}
	
	@GetMapping("/get")
	public String getPayment()
	{
		return "UPI, CASH";
	}
}
