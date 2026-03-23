package com.lpu.users.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lpu.users.Entity.Users;

@Repository
public interface UsersRepository extends JpaRepository<Users, Integer>{

}
