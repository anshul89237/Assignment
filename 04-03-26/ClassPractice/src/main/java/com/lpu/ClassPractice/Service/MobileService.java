package com.lpu.ClassPractice.Service;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.lpu.ClassPractice.DTO.MobileDTO;
import com.lpu.ClassPractice.Entity.Mobile;

public interface MobileService {
	
	public MobileDTO addMobile(MobileDTO mobileDto);
	
	public List<MobileDTO> findAll();
	
	public MobileDTO fetchById(int id);
	
	public MobileDTO updateMobile(int id, MobileDTO dto);
	
	public void deleteById(int id);
	
	List<MobileDTO> searchByBrand(String brandName);
	
	public String uploadMobileImage(int id, MultipartFile file) throws IOException;
}
