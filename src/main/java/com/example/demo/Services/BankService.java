package com.example.demo.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.Bank;
import com.example.demo.Helpers.BankRequestBody;
import com.example.demo.Repository.AccountRepo;
import com.example.demo.Repository.BankRepo;
import com.example.demo.Repository.TransactionRepo;
@Service
public class BankService {
    public final BankRepo repo;
    public final AccountRepo accountRepo;
    public final TransactionRepo transactionRepo;

    public BankService(BankRepo repo, AccountRepo accountRepo, TransactionRepo transactionRepo) {
        this.repo = repo;
        this.accountRepo = accountRepo;
        this.transactionRepo = transactionRepo;
    }

    public List<Bank> getAllBanks() {
        return this.repo.findAll();
    }

    public Bank createNewBank(BankRequestBody bankrequest) {
        Bank bank = new Bank();
        bank.name = bankrequest.name;
        return this.repo.save(bank);
    }
}
