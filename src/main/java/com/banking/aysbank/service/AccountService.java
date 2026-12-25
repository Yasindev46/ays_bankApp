package com.banking.aysbank.service;

import com.banking.aysbank.model.Account;
import com.banking.aysbank.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService {

    @Autowired
    AccountRepository repo;

    public List<Account> getAllAccounts() {
        return repo.findAll();
    }

    public Account getAccountById(int id) {
        return repo.findById(id).orElse(null);
    }

    public Account addAccount(Account acc) {
        return repo.save(acc);
    }

    public Account getAccountByID(int id) { return repo.findById(id).orElse(null); }

    public void deleteAccount(int id) { repo.deleteById(id);}

    public Account updateAccount(Account acc) { return repo.save(acc);}

    public List<Account> searchAccountByName(String name) { return repo.searchAccount(name);
    }

    public Account depositAmount(Account acc,double amount) {
        double balance = acc.getBalance() + amount;
        acc.setBalance(balance);
        return repo.save(acc);
    }
}
