package com.lpu.demo.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.lpu.demo.config.RabbitConfig;
import com.lpu.demo.dto.ProcessingMessageDto;

@Service
public class ProcessingService {
	
	@RabbitListener(queues = RabbitConfig.QUEUE_NAME)
	public void recieveMessage(ProcessingMessageDto message)
	{
		System.err.println("Recharge message recieved for " + message.getMobileNumber());
	}
}
