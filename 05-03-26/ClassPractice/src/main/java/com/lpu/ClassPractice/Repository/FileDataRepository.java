package com.lpu.ClassPractice.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lpu.ClassPractice.Entity.FileData;

@Repository
public interface FileDataRepository extends JpaRepository<FileData, Long>{
	
}
