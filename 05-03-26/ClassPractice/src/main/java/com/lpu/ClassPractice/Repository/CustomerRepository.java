package com.lpu.ClassPractice.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lpu.ClassPractice.Entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer>{
	
	Customer findByUsername(String username);
}
