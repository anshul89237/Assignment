package com.lpu.SpringBootDemo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lpu.SpringBootDemo.Entity.College;

@Repository
public interface CollegeRepository extends JpaRepository<College, Integer>{
	
}
