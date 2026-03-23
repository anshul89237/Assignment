package com.lpu.ClassPractice.Controller;

import java.io.IOException;
import java.net.http.HttpHeaders;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ContentDisposition;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.lpu.ClassPractice.Entity.FileData;
import com.lpu.ClassPractice.Repository.FileDataRepository;

@RestController
@RequestMapping("/api")
public class FileDataController {
		
	@Autowired
	private FileDataRepository repository;
	
	@PostMapping("/upload")
	public String upload(@RequestParam("file") MultipartFile file) throws IOException
	{
		FileData f = new FileData();
		
		f.setFileName(file.getOriginalFilename());
		f.setFieldType(file.getContentType());
		f.setData(file.getBytes());
		
		FileData save = repository.save(f);
		
		return "File upload in DB with id: " + save.getId();
	}
	
	
	@DeleteMapping("/delete/{id}")
	public String delete(@PathVariable Long id) 
	{
		repository.deleteById(id);	
		return "Delete Successfully";
	}
	
	@GetMapping("/download/{id}")
	public ResponseEntity<byte[]> download(@PathVariable Long id)
	{
		FileData file = repository.findById(id).orElseThrow(() -> new RuntimeException("File not found with id: " + id));
		
		return ResponseEntity.ok().header(org.springframework.http.HttpHeaders.CONTENT_DISPOSITION, "inline;filename=\"" + file.getFileName()) // inline, attachment
				.header(org.springframework.http.HttpHeaders.CONTENT_TYPE, file.getFieldType()) 
				.body(file.getData());
	}
}





