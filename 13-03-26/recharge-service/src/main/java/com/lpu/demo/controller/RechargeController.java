package com.lpu.demo.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.demo.dto.RequestMessageDto;
import com.lpu.demo.service.RechargeService;

@RestController
@RequestMapping("/recharge")
public class RechargeController {
	
	private final RechargeService service;

	public RechargeController(RechargeService service) {
		this.service = service;
	}
	
	@PostMapping("/sendMessage")
	public String sendRequest(@RequestBody RequestMessageDto message)
	{
		return service.sendRequest(message);
	}
	
	@PostMapping("/sendPayment/{amount}")
	public String sendPayment(@PathVariable String amount)
	{
		return service.sendPayment(amount);
	}
	
	// client(message) -> controller(message) -> service(message) -> RabbitMQ(send message to queue) -> Consumer
}
