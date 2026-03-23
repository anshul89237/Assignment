package com.lpu.ClassPractice.Controller;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.ClassPractice.Entity.Customer;
import com.lpu.ClassPractice.Service.CustomerService;

@RestController
@RequestMapping("/customer")
public class CustomerController {
	
	private CustomerService service;
	public CustomerController(CustomerService service) {
		super();
		this.service = service;
	}
	
	@PostMapping("/register")
	public Customer register(@RequestBody Customer customer)
	{
		return service.saveCustomer(customer);
	}
	
	@GetMapping("/public")
	public String homePage()
	{
		return "Public Page";
	}
	
	@GetMapping("/csrf")
	public CsrfToken token(CsrfToken token)
	{
		return token;
	}
	
	@PostMapping("/save")
	public String save()
	{
		return "Saved";
	}
	
	@GetMapping("/account")
	public String account()
	{
		return "Account Details";
	}
	
	@DeleteMapping("/delete/{id}")
	public String delete(@PathVariable int id)
	{
		service.deleteCustomerById(id);
		return "Account Deleted";
	}

	@PutMapping("/update")
	public String update()
	{
		return "Account Details";
	}
}
