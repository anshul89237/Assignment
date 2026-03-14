package com.lpu.product.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lpu.product.Entity.Product;
import com.lpu.product.Repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	private ProductRepository repository;
	
	public Product saveProduct(Product product)
	{
		return repository.save(product);
	}
	
	public Product findById(int id)
	{
		return repository.findById(id).orElse(null);
	}
}
