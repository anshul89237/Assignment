package com.lpu.book_service.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import com.lpu.book_service.dto.Books;
import com.lpu.book_service.service.BookService;


@Component
public class OrderConsumer {
	
	private BookService service;

	public OrderConsumer(BookService service) {
		this.service = service;
	}
	
	@RabbitListener(queues = "Book_Queue")
	public void recieve(Books book)
	{
		System.out.println("Order Recieved " + book.getId());
		service.reduceStock(book., 0);
	}
}
