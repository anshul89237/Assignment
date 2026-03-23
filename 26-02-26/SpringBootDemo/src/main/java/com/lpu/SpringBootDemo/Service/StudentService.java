package com.lpu.SpringBootDemo.Service;

import java.util.List;
import java.util.Optional;
import com.lpu.SpringBootDemo.SpringBootDemoApplication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lpu.SpringBootDemo.Entity.Student;
import com.lpu.SpringBootDemo.Repository.StudentRepository;

@Service
public class StudentService {

	
	@Autowired
	private StudentRepository stuRepository;

		
	public Student saveStudent(Student student)
	{
		return stuRepository.save(student);
	}
	
	public Student findStudentById(int id)
	{
//		Optional<Student> optional = repository.findById(id);
//		if(optional.isPresent())
//			return optional.get();
//		return null;
		return stuRepository.findById(id).orElse(null);
	}
	
	public void deleteStudent(Student student)
	{
		stuRepository.delete(student);
	}
	
	public List<Student> findAllStudent()
	{
		return stuRepository.findAll();
	}
	
	public void deleteById(int id)
	{
		stuRepository.deleteById(id);
	}
	
	public List<Student> saveAll(List<Student> student)
	{
		return stuRepository.saveAll(student);
	}
}

