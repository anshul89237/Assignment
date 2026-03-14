package com.lpu.payment.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lpu.payment.Entity.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Integer>{
	
}
