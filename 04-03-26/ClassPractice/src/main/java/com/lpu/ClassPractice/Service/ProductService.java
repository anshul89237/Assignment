package com.lpu.ClassPractice.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.lpu.ClassPractice.Entity.Product;
import com.lpu.ClassPractice.Repository.ProductRepository;

@Service
public class ProductService {
	
	private ProductRepository repository;

	@Autowired
	public ProductService(ProductRepository repository) {
		super();
		this.repository = repository;
	}
	
	public List<Product> saveProduct(List<Product> products)
	{
		return repository.saveAll(products);
	}
	
	public List<Product> productPagination(int pageNumber, int size)
	{
		Pageable pageable =  PageRequest.of(pageNumber, size);
		
		return repository.findAll(pageable).getContent();
	}
	
	public List<Product> sortProductPage(int pageNumber, int size, String field)
	{
		Pageable pageable = PageRequest.of(pageNumber, size, Sort.by(field).descending());
		return repository.findAll(pageable).getContent();
	}
	
	public List<Product> sortProductByFieldDesc(String field)
	{
		return repository.findAll(Sort.by(field).descending());
	}
	
	public List<Product> sortProductByFieldAsc(String field)
	{
		return repository.findAll(Sort.by(field).ascending());
	}
}
