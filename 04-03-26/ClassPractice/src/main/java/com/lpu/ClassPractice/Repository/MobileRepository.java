package com.lpu.ClassPractice.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lpu.ClassPractice.Entity.Mobile;

@Repository
public interface MobileRepository extends JpaRepository<Mobile, Integer>{
	
	List<Mobile> findByBrandNameIgnoreCase(String brandName);
}
