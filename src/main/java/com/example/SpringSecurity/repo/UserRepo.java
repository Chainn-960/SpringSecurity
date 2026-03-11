package com.example.SpringSecurity.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.SpringSecurity.model.Users;

@Repository

public interface UserRepo  extends JpaRepository< Users , Integer>{
com.example.SpringSecurity.service.Users findByUsername(String username);
    
}