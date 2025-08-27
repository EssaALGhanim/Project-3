package com.example.project3.Repository;

import com.example.project3.Model.Account;
import com.example.project3.Model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccountRepository extends JpaRepository<Account, Integer> {
    Account findAccountById(Integer id);

    Account findAccountByAccountNumber(String accountNumber);

    List<Account> findAllByCustomer(Customer customer);
}
