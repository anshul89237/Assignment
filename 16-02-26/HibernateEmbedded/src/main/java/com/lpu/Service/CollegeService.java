package com.lpu.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.lpu.DAO.CollegeDao;
import com.lpu.Entity.College;

@Component
public class CollegeService {
	
	@Autowired
	private CollegeDao service;
	
	public void registerCollege(College college)
	{
		service.saveCollege(college);
	}
}
