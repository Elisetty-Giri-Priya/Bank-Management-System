package com.example.demo.Services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.Account;
import com.example.demo.Entity.Bank;
import com.example.demo.Entity.Transaction;
import com.example.demo.Exceptions.AccountNotFoundException;
import com.example.demo.Exceptions.BankNotFoundException;
import com.example.demo.Helpers.AccountBalance;
import com.example.demo.Helpers.BankBalance;
// import com.example.demo.Helpers.BankRequestBody;
import com.example.demo.Helpers.CreateAccountRequest;
import com.example.demo.Helpers.TransactionRequest;
import com.example.demo.Repository.AccountRepo;
import com.example.demo.Repository.BankRepo;
import com.example.demo.Repository.TransactionRepo;

@Service
public class AccountService {
    public final BankRepo repo;
    public final AccountRepo accountRepo;
    public final TransactionRepo transactionRepo;

    public AccountService(BankRepo repo, AccountRepo accountRepo, TransactionRepo transactionRepo) {
        this.repo = repo;
        this.accountRepo = accountRepo;
        this.transactionRepo = transactionRepo;
    }

    public Account createBankAccount(CreateAccountRequest requestAccount) {
        Account account = new Account();
        account.account_name = requestAccount.account_name;
        account.balance = requestAccount.balance;
        return this.accountRepo.save(account);
    }

    public AccountBalance depositAmount(int account_number, TransactionRequest requestTrans) {
        Account currAccount = this.accountRepo.findById(account_number).orElseThrow(() -> {
            throw new AccountNotFoundException("This account is not found");
        });
        currAccount.balance += requestTrans.amount;
        Transaction transaction = new Transaction();
        transaction.status = "deposit";
        transaction.amount = requestTrans.amount;
        transaction.paymentAt = LocalDate.now();
        // this.transactionRepo.save(transaction);
        currAccount.transactions.add(transaction);
        this.accountRepo.save(currAccount);
        return new AccountBalance(account_number, currAccount.balance);
    }

    public AccountBalance withdrawAmount(int account_number, TransactionRequest requestTransaction) {
        Account currAccount = this.accountRepo.findById(account_number)
                .orElseThrow(() -> {
                    throw new AccountNotFoundException("This account is not found");
                });
        if (requestTransaction.amount > 0 && requestTransaction.amount < currAccount.balance) {
            currAccount.balance -= requestTransaction.amount;
            Transaction transaction = new Transaction();
            transaction.status = "withdraw";
            transaction.amount = requestTransaction.amount;
            transaction.paymentAt = LocalDate.now();
            // this.transactionRepo.save(transaction);
            // transaction = this.transactionRepo.save(transaction);
            currAccount.transactions.add(transaction);
            this.accountRepo.save(currAccount);
        } else {
            System.out.println("your amount is not valid to perform withdrawl");
        }
        return new AccountBalance(account_number, currAccount.balance);
    }

    public BankBalance totalAmountOfAllBalance(int bank_id) {
        Bank bank = this.repo.findById(bank_id).orElseThrow(() -> {
            throw new BankNotFoundException(bank_id);
        });
        List<Account> accounts = bank.accounts;
        double curr_balance = accounts.stream()
                .map((account) -> {
                    return account.balance;
                }).reduce((sum, number) -> {
                    return sum + number;
                }).get();
        System.out.println("This bank total balance is " + curr_balance);
        return new BankBalance(bank_id, curr_balance);

    }
}
