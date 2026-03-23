package com.lpu.Boot2.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lpu.Boot2.Entity.Company;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Integer> {

}
