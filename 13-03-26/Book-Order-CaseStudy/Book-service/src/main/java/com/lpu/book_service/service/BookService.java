package com.lpu.book_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.lpu.book_service.dto.Books;
import com.lpu.book_service.repository.BookRepository;

@Service
public class BookService {
	
	private BookRepository repository;

	public BookService(BookRepository repository) {
		this.repository = repository;
	}
	
	public Books saveBook(Books book)
	{
		return repository.save(book);
	}
	
	public List<Books> findAll()
	{
		return repository.findAll();
	}
	
	public Books updateBook(int id, Books book)
	{
		Books b = repository.findById(id).orElse(null);
		
		if(b == null)
			return null;
		
		b.setTitle(book.getTitle());
		b.setAuthor(book.getAuthor());
		b.setPrice(book.getPrice());
		b.setStock(book.getStock());
		
		return repository.save(b);
	}
	
    public void reduceStock(int id, int quantity) 
    {
        Books book = repository.findById(id).orElseThrow();
        
        book.setStock(book.getStock() - quantity);
        
        repository.save(book);
    }
}
