package com.example.demo.Model;

import java.util.ArrayList;

public class Bank {
    public String name;
    public int bank_id;
    public ArrayList<Account> accounts;
    private static int next_bank_id=1001;
   public Bank(String n){
        this.name=n;
        this.bank_id=next_bank_id++;
        this.accounts= new ArrayList<>();
    }
}
