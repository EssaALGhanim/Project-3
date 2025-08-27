package com.example.project3.Service;

import com.example.project3.Api.ApiException;
import com.example.project3.Model.Account;
import com.example.project3.Model.Customer;
import com.example.project3.Repository.AccountRepository;
import com.example.project3.Repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;

    public List<Account> findAllAccounts() {
        return accountRepository.findAll();
    }

    public List<Account> findAllMyAccounts(Integer customer_id) {
        Customer customer = customerRepository.findCustomerById(customer_id);
        if (customer == null) {
            throw new ApiException("Customer not found");
        }
        List<Account> accounts = accountRepository.findAllByCustomer(customer);
        if (accounts.isEmpty()) {
            throw new ApiException("No accounts found under this customer");
        }
        return accounts;
    }

    public Account findAccountById(Integer id, Integer customer_id) {
        Customer customer = customerRepository.findCustomerById(customer_id);
        if (customer == null){
            throw new ApiException("Customer not found");
        }
        Account account = accountRepository.findAccountById(id);
        if (account == null){
            throw new ApiException("Account not found");
        }
        if (!customer.getAccounts().contains(account)){
            throw new ApiException("Unauthorized");
        }
        return account;
    }


    public void deleteMyAccount(Integer id, Integer customer_id) {
        Customer customer = customerRepository.findCustomerById(customer_id);
        if (customer == null) {
            throw new ApiException("Customer not found");
        }
        Account account = accountRepository.findAccountById(id);
        if (account == null) {
            throw new ApiException("Account not found");
        }
        if (!customer.getAccounts().contains(account)) {
            throw new ApiException("Unauthorized");
        }
        accountRepository.deleteById(id);
    }

    public void deleteAccount(Integer id) {
        Account account = accountRepository.findAccountById(id);
        if (account == null) {
            throw new ApiException("Account not found");
        }
        accountRepository.delete(account);
    }

    public void activateAccountByAdmin(Integer id) {
        Account account = accountRepository.findAccountById(id);
        if (account == null){
            throw new ApiException("Account not found");
        }
        account.setIsActive(true);
        accountRepository.save(account);
    }

    public void banAccountByAdmin(Integer id) {
        Account account = accountRepository.findAccountById(id);
        if (account == null){
            throw new ApiException("Account not found");
        }
        account.setIsActive(false);
        accountRepository.save(account);
    }


    public void deposit(String accountNumber, Integer customer_id, Double amount) {
        if (amount <= 0) {
            throw new ApiException("Amount must be greater than 0");
        }
        Customer customer = customerRepository.findCustomerById(customer_id);
        if (customer == null) {
            throw new ApiException("Customer not found");
        }
        Account account = accountRepository.findAccountByAccountNumber(accountNumber);
        if (account == null) {
            throw new ApiException("Account not found");
        }
        if(!account.getIsActive()){
            throw new ApiException("Account is not active");
        }
        if (!customer.getAccounts().contains(account)) {
            throw new ApiException("Unauthorized");
        }

        account.setBalance(account.getBalance() + amount);
        accountRepository.save(account);
    }

    public void withdraw(String accountNumber, Integer customer_id, Double amount) {
        Customer customer = customerRepository.findCustomerById(customer_id);
        if (customer == null) {
            throw new ApiException("Customer not found");
        }
        Account account = accountRepository.findAccountByAccountNumber(accountNumber);
        if (account == null) {
            throw new ApiException("Account not found");
        }
        if(!account.getIsActive()){
            throw new ApiException("Account is not active");
        }
        if (!customer.getAccounts().contains(account)) {
            throw new ApiException("Unauthorized");
        }
        if (account.getBalance() < amount) {
            throw new ApiException("Insufficient balance");
        }
        account.setBalance(account.getBalance() - amount);
        accountRepository.save(account);
    }

    public void transfer(String accountNumber, Integer customer_id, Double amount, String target_accountNumber) {
        if (amount <= 0) {
            throw new ApiException("Amount must be greater than 0");
        }
        Customer customer = customerRepository.findCustomerById(customer_id);
        if (customer == null) {
            throw new ApiException("Customer not found");
        }
        Account account = accountRepository.findAccountByAccountNumber(accountNumber);
        if (account == null) {
            throw new ApiException("Account not found");
        }
        if(!account.getIsActive()){
            throw new ApiException("Account is not active");
        }
        if (!customer.getAccounts().contains(account)) {
            throw new ApiException("Unauthorized");
        }
        if (account.getBalance() < amount) {
            throw new ApiException("Insufficient balance");
        }

        Account targetAccount = accountRepository.findAccountByAccountNumber(target_accountNumber);
        if (targetAccount == null) {
            throw new ApiException("Target account not found");
        }
        if(!targetAccount.getIsActive()){
            throw new ApiException("Target account is not active");
        }
        account.setBalance(account.getBalance() - amount);
        targetAccount.setBalance(targetAccount.getBalance() + amount);
        accountRepository.save(account);
        accountRepository.save(targetAccount);
    }
}
