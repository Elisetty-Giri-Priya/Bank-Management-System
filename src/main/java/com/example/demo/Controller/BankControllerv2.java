package com.example.demo.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Account;
import com.example.demo.Entity.Bank;
import com.example.demo.Entity.Transaction;
import com.example.demo.Helpers.AccountBalance;
import com.example.demo.Helpers.BankBalance;
import com.example.demo.Helpers.BankRequestBody;
import com.example.demo.Helpers.CreateAccountRequest;
import com.example.demo.Helpers.TransactionBalance;
import com.example.demo.Helpers.TransactionRequest;
import com.example.demo.Services.AccountService;
import com.example.demo.Services.BankService;
import com.example.demo.Services.TransactionService;


import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/bank")
public class BankControllerv2 {
    // private final BankRepo repo;
    // private final AccountRepo accountRepo;
    // private final TransactionRepo transactionRepo;

    // public BankControllerv2(BankRepo repo, AccountRepo accountRepo,
    // TransactionRepo transactionRepo) {
    // this.repo = repo;
    // this.accountRepo = accountRepo;
    // this.transactionRepo = transactionRepo;
    // }
    private final BankService bankService;
    private final AccountService accountService;
    private final TransactionService transactionService;

    public BankControllerv2(BankService bs, AccountService as, TransactionService ts) {
        this.bankService = bs;
        this.accountService = as;
        this.transactionService = ts;
    }

    @GetMapping("")
    public List<Bank> getBanks() {
        return bankService.getAllBanks();
    }

    @PostMapping("")
    public Bank createBank(@RequestBody BankRequestBody bankrequest) {
        return bankService.createNewBank(bankrequest);
    }

    @PostMapping("/account/create")
    public Account createAccount(@RequestBody CreateAccountRequest requestAccount) {
        return accountService.createBankAccount(requestAccount);
    }

    @PostMapping("/account/{account_number}/deposit")
    public AccountBalance deposit(@PathVariable("account_number") int account_number,
            @RequestBody TransactionRequest requestTrans) {
        return accountService.depositAmount(account_number, requestTrans);
    }

    @PostMapping("/account/{account_number}/withdraw")
    public AccountBalance withdraw(@PathVariable("account_number") int account_number,
            @RequestBody TransactionRequest requestTransaction) {
        return accountService.withdrawAmount(account_number, requestTransaction);
    }

    @GetMapping("/{bank_id}/balance")
    public BankBalance totalBalanceOfAccount(@PathVariable("bank_id") int bank_id) {
        return accountService.totalAmountOfAllBalance(bank_id);
    }

    @GetMapping("/{bank_id}/deposit/balance")
    public TransactionBalance totalAmountOfTransactions(@PathVariable("bank_id") int bank_id) {
        return transactionService.getAllTransactionsOfAmount(bank_id);
    }

    @GetMapping("/account/{account_number}/transactions")
    public ResponseEntity<List<Transaction>> getAccountTransactions(
            @PathVariable("account_number") int account_number) {
        return transactionService.getAllAccountTransactions(account_number);
    }

}
