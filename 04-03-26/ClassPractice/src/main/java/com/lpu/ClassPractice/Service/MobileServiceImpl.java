package com.lpu.ClassPractice.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.lpu.ClassPractice.DTO.MobileDTO;
import com.lpu.ClassPractice.Entity.FileData;
import com.lpu.ClassPractice.Entity.Mobile;
import com.lpu.ClassPractice.Exception.ResourceNotFoundException;
import com.lpu.ClassPractice.Repository.MobileRepository;

@Service
public class MobileServiceImpl implements MobileService{

	@Autowired
	private MobileRepository repository;
	
	@Override
	//@CachePut(value = "mobileId", key = "#result.id")
	public MobileDTO addMobile(MobileDTO mobileDto) {
		Mobile mobile = dtoToEntity(mobileDto);
		Mobile mob = repository.save(mobile);
		return entityToDto(mob);
	}
	
	@Override
	public String uploadMobileImage(int id, MultipartFile file) throws IOException
	{
		Mobile mobile = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Mobile not found with id " + id));
		
		FileData f = new FileData();
		
		f.setFileName(file.getOriginalFilename());
		f.setFieldType(file.getContentType());
		f.setData(file.getBytes());
		
		mobile.setImage(f);
		repository.save(mobile);
		
		return "Image uploaded successfully for mobile id " + id;
	}

	public MobileDTO entityToDto(Mobile mobile)
	{
		MobileDTO dto = new MobileDTO();
		dto.setId(mobile.getId());
		dto.setBrandName(mobile.getBrandName());
		dto.setModelName(mobile.getModelName());
		dto.setPrice(mobile.getPrice());
		dto.setRam(mobile.getRam());
		dto.setStorage(mobile.getStorage());
		dto.setColor(mobile.getColor());
		
		return dto;
	}
	
	public Mobile dtoToEntity(MobileDTO dto)
	{
		Mobile mobile = new Mobile();
		
		mobile.setBrandName(dto.getBrandName());
		mobile.setModelName(dto.getModelName());
		mobile.setPrice(dto.getPrice());
		mobile.setRam(dto.getRam());
		mobile.setStorage(dto.getStorage());
		mobile.setColor(dto.getColor());
		
		return mobile;
	}
		
	@Override
	@Cacheable(value = "mobileList")
	public List<MobileDTO> findAll() {
	    List<Mobile> list = repository.findAll();
	    List<MobileDTO> dto = new ArrayList<>();

	    for (Mobile mobile : list) {
	        dto.add(entityToDto(mobile));
	    }

	    return dto;
	}

	@Override
	@Cacheable(value = "mobileId", key = "#id")
	public MobileDTO fetchById(int id) {
		Mobile mobile = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Mobile with id " + id + " is not exist"));
		return entityToDto(mobile);
	}

	@Override
	@CachePut(value = "mobileId", key = "#id")
	public MobileDTO updateMobile(int id, MobileDTO mobileDto) {
		Mobile mobile = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Mobile with id " + id + " is not exist"));
		
		mobile.setBrandName(mobileDto.getBrandName());
		mobile.setModelName(mobileDto.getModelName());
		mobile.setPrice(mobileDto.getPrice());
		mobile.setRam(mobileDto.getRam());
		mobile.setStorage(mobileDto.getStorage());
		mobile.setColor(mobileDto.getColor());
		
		Mobile update = repository.save(mobile);
		return entityToDto(update);
	}

	@Override
	@CacheEvict(value = "mobileId", key = "#id", beforeInvocation = true)
	public void deleteById(int id) {
		Mobile mobile = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Mobile with id " + id + " not found"));
        repository.delete(mobile);
	}

	@Override
	@Cacheable(value = "mobileBrand", key = "#brandName")
	public List<MobileDTO> searchByBrand(String brandName) {
		List<Mobile> list = repository.findByBrandNameIgnoreCase(brandName);
        List<MobileDTO> dto = new ArrayList<>();

        for (Mobile mobile : list) 
        {
            dto.add(entityToDto(mobile));
        }
        
        return dto;
	}
}
