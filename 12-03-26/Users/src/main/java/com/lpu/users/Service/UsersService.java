package com.lpu.users.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lpu.users.Entity.Users;
import com.lpu.users.Repository.UsersRepository;

@Service
public class UsersService {
	
	@Autowired
	private UsersRepository repository;
	
	public Users saveUser(Users user)
	{
		return repository.save(user);
	}
	
	public Users findById(int id)
	{
		return repository.findById(id).orElse(null);
	}
}
