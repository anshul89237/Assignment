package com.lpu.SpringBootDemo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.SpringBootDemo.Entity.College;
import com.lpu.SpringBootDemo.Service.CollegeService;

@RestController
@RequestMapping("/college")
public class CollegeController {
		
	@Autowired
	private CollegeService colService;
	
	@PostMapping("/save")
	public String saveCollege(@RequestBody College college)
	{
		colService.saveCollege(college);
		return "College saved";
	}
	
	@GetMapping("/find/{id}")
	public College findById(@PathVariable int id)
	{
		return colService.findById(id);
	}
	
	@DeleteMapping("/delete")
	public String deleteById(@RequestParam int id)
	{
		colService.deleteById(id);
		return "College Deleted";
	}
	
	@GetMapping("/findAll")
	public List<College> findAll()
	{
		return colService.findAllCollege();
	}
}
