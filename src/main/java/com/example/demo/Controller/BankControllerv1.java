package com.example.demo.Controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Helpers.BankRequestBody;
import com.example.demo.Helpers.CreateAccountRequest;
import com.example.demo.Helpers.TransactionRequest;
import com.example.demo.Model.Account;
import com.example.demo.Model.Bank;
import com.example.demo.Model.Banks;
import com.example.demo.Model.Transaction;
import com.example.demo.Model.TypeStatus;
import com.example.demo.Repository.AccountRepo;
import com.example.demo.Repository.BankRepo;
import com.example.demo.Repository.TransactionRepo;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/v1/bank")
public class BankControllerv1 {
    // Banks th_banks = new Banks();
    List<Bank> banks = new ArrayList<>();

    @PostMapping("/{bank_id}/account")
    public Account createAccount(@PathVariable("bank_id") int bank_id, @RequestBody CreateAccountRequest requestBank) {
        for (int i = 0; i < banks.size(); i++) {
            Bank curr_bank = banks.get(i);
            if (curr_bank.bank_id == bank_id) {
                Account curr_account = new Account();
                curr_account.account_name = requestBank.account_name;
                curr_account.balance = requestBank.balance;
                curr_bank.accounts.add(curr_account);
                return curr_account;
            }
        }
        return null;
    }

    @GetMapping("/{bank_id}/account/{account_number}/deposit")
    public double deposit(@PathVariable("bank_id") int bank_id, @PathVariable("account_number") int account_number,
            @RequestBody TransactionRequest bankRequest) {
        if (bankRequest.amount < 0) {
            System.out.println("your amount must be positive");
        } else {
            for (int i = 0; i < banks.size(); i++) {
                Bank curr_bank = banks.get(i);
                if (curr_bank.bank_id == bank_id) {
                    for (int j = 0; j < curr_bank.accounts.size(); j++) {
                        Account curr_account = curr_bank.accounts.get(j);
                        if (curr_account.account_number == account_number) {
                            curr_account.balance += bankRequest.amount;
                            Transaction curr_transacation = new Transaction();
                            curr_transacation.status = TypeStatus.deposit;
                            curr_transacation.amount = bankRequest.amount;
                            curr_transacation.paymentAt = LocalDateTime.now();
                            curr_account.transactions.add(curr_transacation);
                            System.out.println(bankRequest.amount
                                    + "is deposited to your account.Your total balance is: " + curr_account.balance);
                            return curr_account.balance;
                        }
                    }
                    break;
                }
            }
        }
        return -1;
    }

    @GetMapping("/{bank_id}/account/{account_number}/withdraw")
    public double withdraw(@PathVariable("bank_id") int bank_id, @PathVariable("account_number") int account_number,
            @RequestBody TransactionRequest bankRequest) {
        if (bankRequest.amount < 0) {
            System.out.println("your amount must be positive");
        } else {
            for (int i = 0; i < banks.size(); i++) {
                Bank curr_bank = banks.get(i);
                if (curr_bank.bank_id == bank_id) {
                    for (int j = 0; j < curr_bank.accounts.size(); j++) {
                        Account curr_account = curr_bank.accounts.get(j);
                        if (curr_account.account_number == account_number) {
                            if (bankRequest.amount < curr_account.balance) {
                                curr_account.balance -= bankRequest.amount;
                                Transaction curr_transacation = new Transaction();
                                curr_transacation.status = TypeStatus.withdraw;
                                curr_transacation.amount = bankRequest.amount;
                                curr_transacation.paymentAt = LocalDateTime.now();
                                curr_account.transactions.add(curr_transacation);
                                System.out.println(bankRequest.amount
                                        + "is debited to your account.Your total balance is: " + curr_account.balance);
                                return curr_account.balance;
                            } else {
                                System.out.println("your account does not have that much of amount!");
                            }
                        }
                    }
                    break;
                }
            }
        }
        return -1;
    }

    @GetMapping("/{bank_id}/account")
    public ArrayList<Account> getAllAccounts(@PathVariable("bank_id") int bank_id) {
        ArrayList<Account> list = new ArrayList<>();
        for (int i = 0; i < banks.size(); i++) {
            Bank curr_bank = banks.get(i);
            if (curr_bank.bank_id == bank_id) {
                for (int j = 0; j < curr_bank.accounts.size(); j++) {
                    Account curr_account = curr_bank.accounts.get(j);
                    list.add(curr_account);
                }
                break;
            }
        }
        return list;
    }

    @GetMapping("/{bank_id}/account/{account_number}/transactions")
    public ArrayList<Transaction> getAllTransactions(@PathVariable("bank_id") int bank_id,
            @PathVariable("account_number") int account_number) {
        ArrayList<Transaction> list = new ArrayList<>();
        for (int i = 0; i < banks.size(); i++) {
            Bank curr_bank = banks.get(i);
            if (curr_bank.bank_id == bank_id) {
                for (int j = 0; j < curr_bank.accounts.size(); j++) {
                    Account curr_account = curr_bank.accounts.get(j);
                    if (curr_account.account_number == account_number) {
                        for (int k = 0; k < curr_account.transactions.size(); k++) {
                            Transaction curr_transaction = curr_account.transactions.get(k);
                            list.add(curr_transaction);
                        }
                        break;
                    }
                }

            }
        }
        return list;
    }

    @GetMapping("")
    public ArrayList<Bank> getAllBanks() {
        ArrayList<Bank> list = new ArrayList<>();
        for (int i = 0; i < banks.size(); i++) {
            Bank curr_bank = banks.get(i);
            list.add(curr_bank);
        }
        return list;
    }

    @PostMapping("")
    public Bank createBank(@RequestBody BankRequestBody bankRequest) {
        Bank bank = new Bank(bankRequest.name);
        banks.add(bank);
        return bank;
    }

}
