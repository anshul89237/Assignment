package com.lpu.demo.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;

import com.lpu.demo.config.RabbitConfig;

public class DLQListener {
	
	@RabbitListener(queues = RabbitConfig.DLQ_NAME)
	public void dlqMessage(String message)
	{
		System.err.println("amount value is invalid " + message);
	}
}
