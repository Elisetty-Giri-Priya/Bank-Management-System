package com.example.demo.Entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="Bank")
public class Bank {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    public int bank_id;

    public String name;
    @OneToMany(cascade =CascadeType.ALL )
    public List<Account> accounts;
}
