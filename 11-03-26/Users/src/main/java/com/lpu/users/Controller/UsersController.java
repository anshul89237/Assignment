package com.lpu.users.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.lpu.users.Entity.Payment;
import com.lpu.users.Entity.Users;
import com.lpu.users.Impl.PaymentFeignClientIMPL;
import com.lpu.users.Service.UsersService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
@RequestMapping("/user")
public class UsersController {

	@Autowired
	private PaymentFeignClientIMPL client;
	
	@Autowired
	private UsersService service;
	
	@PostMapping("/register")
	public Users registerUser(@RequestBody Users user)
	{
		return service.saveUser(user);
	}
	
	@GetMapping("/data")
	public String userData()
	{
		return "User data from user service";
	}
	
	@GetMapping("find/{id}")
	public Users findById(@PathVariable int id)
	{
		return service.findById(id);
	}
	
	@GetMapping("/paymentId/{id}")
	public ResponseEntity<String> takeDataFromPayment(@PathVariable int id)
	{
		String url = "http://localhost:8082/payment/find/{id}";
		RestTemplate template = new RestTemplate();
		ResponseEntity<String> response = template.exchange(url, HttpMethod.GET, null, String.class, id);
		return response;
	}
	
	@GetMapping("/payment/findAll")
	public ResponseEntity<List> findAllPayment()
	{
		String url = "http://localhost:8082/payment/findAll";
		RestTemplate template = new RestTemplate();
		List<String> list = template.getForObject(url, List.class);
		return ResponseEntity.ok(list);
	}
	
	@GetMapping("/get")
	public String getPayment()
	{
		return client.getPayment();
	}
	
	@PostMapping("/save")
	public Payment savePayment(@RequestBody Payment payment)
	{
		return client.savePayment(payment);
	}
	
	int count = 0;
	@CircuitBreaker(name = "demoService", fallbackMethod = "fallBackMethod")
	public String getCount()
	{
		count++;
		System.out.println("Service called : " + count);
		
		if(count <= 3)
			return "Request successful : " + count;
		
		if(count == 15)
			count = 0;
		
		throw new RuntimeException("Service failed " + count);
 	}
	
	public String fallBackMethod(Exception ex)
	{
		System.out.println("Fallback executed");
		return "Fallback response - Circuit Breaker active";
	}
}
