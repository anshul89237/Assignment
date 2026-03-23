package com.lpu.ClassPractice.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lpu.ClassPractice.Entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer>{

}
