package com.example.project3.Service;

import com.example.project3.Api.ApiException;
import com.example.project3.DTO.CustomerDTO;
import com.example.project3.Model.Account;
import com.example.project3.Model.Customer;
import com.example.project3.Model.User;
import com.example.project3.Repository.AccountRepository;
import com.example.project3.Repository.AuthRepository;
import com.example.project3.Repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor
@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final AuthRepository authRepository;
    private final AccountRepository accountRepository;

    public List<Customer> findAllCustomers() {
        return customerRepository.findAll();
    }

    public void registerCustomer(CustomerDTO customerDTO) {
        User user = new User(null, customerDTO.getName(),new BCryptPasswordEncoder().encode(customerDTO.getPassword()),customerDTO.getName(),customerDTO.getEmail(),"CUSTOMER",null,null);
        Customer customer = new Customer(null,customerDTO.getPhoneNumber(),null,null);
        customer.setUser(user);
        user.setCustomer(customer);
        authRepository.save(user);
        customerRepository.save(customer);
    }

    public void updateUserInfoCustomer(Integer id, CustomerDTO customerDTO, Integer customer_id){
        Customer customer = customerRepository.findCustomerById(customer_id);
        if (customer == null){
            throw new ApiException("Customer not found");
        }
        Customer oldCustomer = customerRepository.findCustomerById(id);
        if (oldCustomer == null){
            throw new ApiException("Customer not found");
        }
        if (!Objects.equals(customer.getId(), id)){
            throw new ApiException("Unauthorized");
        }
        customer.setPhoneNumber(customerDTO.getPhoneNumber());
        customer.getUser().setUsername(customerDTO.getName());
        customer.getUser().setPassword(customerDTO.getPassword());
        customer.getUser().setName(customerDTO.getName());
        customer.getUser().setEmail(customerDTO.getEmail());
        customerRepository.save(customer);
    }

    public void deleteCustomer(Integer id, Integer customer_id){
        Customer customer = customerRepository.findCustomerById(customer_id);
        if (customer == null){
            throw new ApiException("Customer not found");
        }
        Customer oldCustomer = customerRepository.findCustomerById(id);
        if (oldCustomer == null){
            throw new ApiException("Customer not found");
        }
        if (!Objects.equals(customer.getId(), id)){
            throw new ApiException("Unauthorized");
        }
        customerRepository.delete(customer);
    }

    public void deleteCustomerByAdmin(Integer id){
        Customer customer = customerRepository.findCustomerById(id);
        if (customer == null){
            throw new ApiException("Customer not found");
        }
        customerRepository.delete(customer);
    }


    public void addNewAccount(Integer customer_id){
        Customer customer = customerRepository.findCustomerById(customer_id);
        if (customer == null){
            throw new ApiException("Customer not found");
        }

        String accountNumber;
        do {
            accountNumber = String.format("%04d-%04d-%04d-%04d", (int)(Math.random()*10000), (int)(Math.random()*10000), (int)(Math.random()*10000), (int)(Math.random()*10000));
        } while (accountRepository.findAccountByAccountNumber(accountNumber) != null);

        Account account = new Account(null, accountNumber, 0.0, false, customer);
        accountRepository.save(account);
    }

}
