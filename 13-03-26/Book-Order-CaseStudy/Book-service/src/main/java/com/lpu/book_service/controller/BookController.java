package com.lpu.book_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.book_service.dto.Books;
import com.lpu.book_service.service.BookService;

@RestController
@RequestMapping("/books")
public class BookController {
	
	private BookService service;

	public BookController(BookService service) {
		this.service = service;
	}
	
	@PostMapping
	public Books saveBook(@RequestBody Books book)
	{
		return service.saveBook(book);
	}
	
	@GetMapping
	public List<Books> findAll()
	{
		return service.findAll();
	}
	
	@PutMapping("/{id}")
	public Books updateBook(@PathVariable("id") int id, @RequestBody Books book)
	{
		return service.updateBook(id, book);
	}
}
