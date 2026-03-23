package com.lpu.demo.service;

import org.springframework.amqp.AmqpRejectAndDontRequeueException;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.lpu.demo.config.RabbitConfig;
import com.lpu.demo.dto.ProcessingMessageDto;

@Service
public class ProcessingService {
	
	@RabbitListener(queues = RabbitConfig.Recharge_Queue)
	public void recieveMessage(ProcessingMessageDto message)
	{
		System.err.println("Recharge message recieved for " + message.getMobileNumber());
	}
	
	@RabbitListener(queues = RabbitConfig.Payment_Queue)
	public void recievePaymentMessage(String amount)
	{
		if(!amount.equalsIgnoreCase("100"))
			throw new AmqpRejectAndDontRequeueException("amount is not valid enter 100");
		
		System.err.println("Payment done of amount: " + amount);
	}
}
