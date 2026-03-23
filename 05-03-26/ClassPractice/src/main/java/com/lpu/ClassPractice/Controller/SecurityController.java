package com.lpu.ClassPractice.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecurityController {
	
	@GetMapping("/reg")
	public String regUser()
	{
		return "Register Successfully";
	}
	
	@GetMapping("/hi")
	public String sayHii()
	{
		return "Hiiii";
	}
	
	@GetMapping("/home")
	public String home()
	{
		return "Home";
	}
}
