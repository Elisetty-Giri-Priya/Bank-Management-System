package com.example.demo.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Account;
import com.example.demo.Entity.Bank;
import com.example.demo.Entity.Transaction;
import com.example.demo.Exceptions.BankNotFoundException;
import com.example.demo.Helpers.TransactionBalance;
// import com.example.demo.Helpers.TransactionRequest;
import com.example.demo.Repository.AccountRepo;
import com.example.demo.Repository.BankRepo;
import com.example.demo.Repository.TransactionRepo;

@Service
public class TransactionService {
    private final BankRepo repo;
    private final AccountRepo accountRepo;
    private final TransactionRepo transactionRepo;

    public TransactionService(BankRepo repo, AccountRepo accRepo, TransactionRepo transRepo) {
        this.repo = repo;
        this.accountRepo = accRepo;
        this.transactionRepo = transRepo;
    }

    public ResponseEntity<List<Transaction>> getAllAccountTransactions(int account_number) {
        Optional<Account> curAccount = this.accountRepo.findById(account_number);
        if (curAccount.isPresent()) {
            Account account = curAccount.get();
            List<Transaction> list = account.transactions;
            return ResponseEntity.ok(list);
        }
        return ResponseEntity.notFound().build();
    }

    public TransactionBalance getAllTransactionsOfAmount(int bank_id) {
        Bank bank = this.repo.findById(bank_id).orElseThrow(() -> {
            throw new BankNotFoundException(bank_id);
        });
        List<Account> accounts = bank.accounts;
        double totalDepositAmount = accounts.stream()
                .map((account) -> {
                    return account.transactions;
                })
                .reduce((totallist, accountTransactions) -> {
                    totallist.addAll(accountTransactions);
                    return totallist;
                })
                .orElseThrow(() -> {
                    throw new BankNotFoundException(bank_id);
                }).stream().filter((transaction) -> {
                    return transaction.status.equals("deposit");
                }).map((transaction) -> transaction.amount)
                .reduce((sum, transactionAmount) -> {
                    return sum + transactionAmount;
                }).get();
        System.out.println("This bank total balance is " + totalDepositAmount);
        return new TransactionBalance(bank_id, totalDepositAmount);
    }
}
