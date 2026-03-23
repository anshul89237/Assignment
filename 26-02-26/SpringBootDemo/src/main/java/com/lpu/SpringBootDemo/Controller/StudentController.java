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

import com.lpu.SpringBootDemo.Entity.Student;
import com.lpu.SpringBootDemo.Service.StudentService;

@RestController

public class StudentController {
	
	@Autowired
	private StudentService stuService;
	
	@PostMapping("/student")
	public Student save(@RequestBody Student student)
	{
		return stuService.saveStudent(student);
	}
	
	@GetMapping("/student/{id}")
	public Student fetchStudentById(@PathVariable int id)
	{
		return stuService.findStudentById(id);
	}
	
	@DeleteMapping("/student")
	public String deleteStudent(@RequestBody Student student)
	{
		stuService.deleteStudent(student);
		return "Student Deleted";
	}
	
	@GetMapping("/student")
	public List<Student> findAllStudents()
	{
		return stuService.findAllStudent();
	}
	
	
	@DeleteMapping("/delete")
	public String deleteById(@RequestParam int id)
	{
		stuService.deleteById(id);
		return "student deleted";
	}
	
	@PostMapping("/studentAll")
	public List<Student> saveAllStudent(@RequestBody List<Student> student)
	{
		return stuService.saveAll(student);
	}
}
