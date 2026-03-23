package com.lpu.ClassPractice.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.lpu.ClassPractice.Entity.Customer;
import com.lpu.ClassPractice.Repository.CustomerRepository;

@Service
public class CustomerUserDetailService implements UserDetailsService{
	
	@Autowired
	private CustomerRepository repository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Customer customer = repository.findByUsername(username);
		

        if (customer == null) {
            throw new UsernameNotFoundException("User not found: " + username);
        }
		
		return new CustomerUserDetails(customer);
	}
}
