package com.lpu.SpringBootDemo.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/lpu")
public class LpuController {
		
	@RequestMapping("/m1")
	public String m1()
	{
		return "m1";
	}
	
	@PostMapping("/student")
	public String saveStudent()
	{
		return "Student Saved";
	}
	
	@PostMapping("/trainer")
	public String saveTrainer()
	{
		return "Trainer Saved";
	}
	
	@PostMapping("security")
	public String saveSecurity()
	{
		return "Security Saved";
	}
}
