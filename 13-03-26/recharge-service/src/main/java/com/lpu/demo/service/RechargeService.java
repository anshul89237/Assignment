package com.lpu.demo.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import com.lpu.demo.config.RabbitConfig;
import com.lpu.demo.dto.RequestMessageDto;

@Service
public class RechargeService {
	
	private final RabbitTemplate rabbitTemplate;

	public RechargeService(RabbitTemplate rabbitTemplate) {
		this.rabbitTemplate = rabbitTemplate;
	}
	
	public String sendRequest(RequestMessageDto message)
	{
		rabbitTemplate.convertAndSend(RabbitConfig.Exchange_Name, RabbitConfig.recharge_key, message);
		return "Request sent to queue";
	}
	
	public String sendPayment(String message)
	{
		rabbitTemplate.convertAndSend(RabbitConfig.Exchange_Name, RabbitConfig.payment_key, message);
		return "Payment request sent to queue";
	}
}
