package com.example.demo.Model;

import java.util.ArrayList;

public class Account {
    public String account_name;
    public double balance;
    private static int next_account_number=5001;
    public int account_number=next_account_number++;
    public ArrayList<Transaction> transactions= new ArrayList<>();
    

}
