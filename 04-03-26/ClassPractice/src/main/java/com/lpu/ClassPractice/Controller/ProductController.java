package com.lpu.ClassPractice.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.ClassPractice.Entity.Product;
import com.lpu.ClassPractice.Service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {
	
	@Autowired
	private ProductService service;
	
	@PostMapping("/saveAll")
	public List<Product> saveAllProduct(@RequestBody List<Product> list) 
	{
		return service.saveProduct(list);
	}
	
	@GetMapping("/page/{pageNumber}/{size}")
	public List<Product> productPage(@PathVariable int pageNumber, @PathVariable int size)
	{
		return service.productPagination(pageNumber, size);
	}
	
	@GetMapping("/sortDesc/{field}")
	public List<Product> sortProductInDesc(@PathVariable String field)
	{
		return service.sortProductByFieldDesc(field);
	}
	
	@GetMapping("/sortAsc/{field}")
	public List<Product> sortProductInAsc(@PathVariable String field)
	{
		return service.sortProductByFieldAsc(field);
	}
	
	@GetMapping("/sortPage/{pageNumber}/{size}/{field}")
	public List<Product> sortByPage(@PathVariable int pageNumber, @PathVariable int size, @PathVariable String field)
	{
		return service.sortProductPage(pageNumber, size, field);
	}
}
