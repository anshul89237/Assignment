package com.lpu.users.Impl;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.lpu.users.Entity.Payment;

@FeignClient("PAYMENT")
public interface PaymentFeignClientIMPL {
	
	@GetMapping("/payment/get")
	public String getPayment();
	
	
	@PostMapping("/payment/save")
	public Payment savePayment(Payment payment);
}
