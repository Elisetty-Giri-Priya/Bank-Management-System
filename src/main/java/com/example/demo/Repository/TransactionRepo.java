package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Entity.Transaction;

public interface TransactionRepo extends JpaRepository<Transaction,Integer>{

    
} 