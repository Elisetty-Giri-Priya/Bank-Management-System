package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Entity.Account;

public interface AccountRepo extends JpaRepository<Account,Integer>{
    
}
