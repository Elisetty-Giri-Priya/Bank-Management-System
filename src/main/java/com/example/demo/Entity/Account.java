package com.example.demo.Entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Account")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public int account_number;

    public String account_name;
    public double balance;
    // @ManyToOne
    // Bank bank;
    // public int bank_id;
    @OneToMany(cascade = CascadeType.ALL)
    public List<Transaction> transactions;

    public Account() {
    }

    public Account(String name, double bal) {
        this.account_name = name;
        this.balance = bal;
        // this.bank_id = id;
    }

    public double getBalance() {
        return balance;
    }

}
