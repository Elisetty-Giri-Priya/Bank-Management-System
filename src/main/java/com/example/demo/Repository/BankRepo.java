package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Bank;

public interface BankRepo extends JpaRepository<Bank,Integer> {

    
} 
