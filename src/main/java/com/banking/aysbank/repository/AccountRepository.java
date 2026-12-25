package com.banking.aysbank.repository;

import com.banking.aysbank.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccountRepository extends JpaRepository<Account, Integer> {
//    @Query("SELECT a from Account a WHERE "+
//    "LOWER(a.accountHolderName) LIKE LOWER(CONCAT('%', :accountHolderName, '%'))")

//    @Query("SELECT p from Account p WHERE "+
//            "LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%'))")

    @Query("SELECT acc FROM Account acc WHERE acc.name LIKE :name%")
    List<Account> searchAccount(String name);

}
