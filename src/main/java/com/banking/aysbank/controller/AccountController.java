package com.banking.aysbank.controller;

import com.banking.aysbank.model.Account;
import com.banking.aysbank.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AccountController {

   @Autowired
    AccountService service;

    @GetMapping
    public String home(){
        return "Welcome to AYS bank.";
    }

    @GetMapping("/account")
    public ResponseEntity<List<Account>> getAllAccounts(){
        List<Account> AccountList=service.getAllAccounts();
        if(AccountList!=null){
            return new ResponseEntity<>(AccountList, HttpStatus.OK);
        }else{
            return new ResponseEntity<>( HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/account")
    public ResponseEntity<String> addAccount(@RequestBody Account account){
        Account savedAccount=service.addAccount(account);
        if(savedAccount!=null){
            return new ResponseEntity<>("Saved", HttpStatus.CREATED);
        }else{
            return new ResponseEntity<>("error", HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/account/{id}")
    public ResponseEntity<Account> getAccountByID(@PathVariable int id){
        Account account= service.getAccountByID(id);

        if(account!=null){
            return new ResponseEntity<>(account,HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/account/{id}")
    public ResponseEntity<String> deleteAccount(@PathVariable int id){
        Account account=service.getAccountByID(id);
        if(account!=null){
            service.deleteAccount(id);
            return new ResponseEntity<>("Deleted successfully",HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/account/{id}")
    public ResponseEntity<Account> updateAccount(@RequestBody Account acc,@PathVariable int id){
        Account account=service.getAccountByID(id);
        if(account!=null){
            Account updatedAccount=service.updateAccount(acc);
            return new ResponseEntity<>(updatedAccount,HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/account/deposit/{id}")
    public ResponseEntity <Account> depositAmount(@RequestParam double amount,@PathVariable int id){
        Account account=service.getAccountByID(id);
          if(account!=null){
            Account updatedAccount= service.depositAmount(account,amount);
            return new ResponseEntity<>(updatedAccount,HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/account/search")
    public ResponseEntity<List<Account>> searchAccount(@RequestParam String name){
        List<Account> account=service.searchAccountByName(name);
        if(account!=null){
            return new ResponseEntity<>(account,HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

}
