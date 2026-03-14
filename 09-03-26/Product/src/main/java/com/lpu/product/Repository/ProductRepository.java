package com.lpu.product.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lpu.product.Entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer>{

}
