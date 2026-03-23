package com.lpu.ClassPractice.Controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.lpu.ClassPractice.DTO.MobileDTO;
import com.lpu.ClassPractice.Repository.MobileRepository;
import com.lpu.ClassPractice.Service.MobileServiceImpl;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/mobiles")
public class MobileController {

	@Autowired
	private MobileServiceImpl service;

	@PostMapping
	public ResponseEntity<MobileDTO> saveMobile(
			@Valid @org.springframework.web.bind.annotation.RequestBody MobileDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(service.addMobile(dto));
	}
	
	@PostMapping("/{id}/image")
	public ResponseEntity<String> uploadMobileImage(@PathVariable int id, @RequestParam MultipartFile file) throws IOException
	{
		return ResponseEntity.ok(service.uploadMobileImage(id, file));
	}

	@PostMapping("/file")

	@GetMapping
	public ResponseEntity<List<MobileDTO>> findAllMobile() {
		return ResponseEntity.status(HttpStatus.OK).body(service.findAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<MobileDTO> getMobileById(@PathVariable int id) {
		return ResponseEntity.status(HttpStatus.OK).body(service.fetchById(id));
	}

	@PutMapping("/{id}")
	public ResponseEntity<MobileDTO> updateMobile(@PathVariable int id,
			@Valid @org.springframework.web.bind.annotation.RequestBody MobileDTO dto) {
		return ResponseEntity.status(HttpStatus.OK).body(service.updateMobile(id, dto));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteMobile(@PathVariable int id) {
		service.deleteById(id);
		return ResponseEntity.ok("Mobile Deleted Successfully");
	}

	@GetMapping("/search")
	public ResponseEntity<List<MobileDTO>> searchByBrand(@RequestParam String brandName) {
		List<MobileDTO> list = service.searchByBrand(brandName);
		return ResponseEntity.status(HttpStatus.OK).body(list);
	}
}
