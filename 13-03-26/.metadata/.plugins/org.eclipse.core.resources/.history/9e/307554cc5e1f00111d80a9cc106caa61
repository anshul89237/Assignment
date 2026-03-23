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
		rabbitTemplate.convertAndSend(RabbitConfig.QUEUE_NAME, message);
		return "Request sent to queue";
	}
}
