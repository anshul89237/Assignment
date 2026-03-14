package com.lpu.order_service.service;

import java.util.List;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import com.lpu.order_service.config.RabbitConfig;
import com.lpu.order_service.dto.Order;
import com.lpu.order_service.repository.OrderRepository;

@Service
public class OrderService {
	
	private OrderRepository repository;
	private RabbitTemplate template;
	
	public OrderService(OrderRepository repository, RabbitTemplate template) {
		this.repository = repository;
		this.template = template;
	}
	
	public Order createOrder(Order order)
	{
		order.setStatus("CREATED");
		
		Order save = repository.save(order);
		
		template.convertAndSend(RabbitConfig.QUEUE_NAME, save);
		
		return save;
	}
	
	public List<Order> findAll()
	{
		return repository.findAll();
	}
}
