package com.example.project3.Controller;

import com.example.project3.DTO.CustomerDTO;
import com.example.project3.Model.User;
import com.example.project3.Service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/customer")
public class CustomerController {
    
    private final CustomerService customerService;

    @GetMapping("/get/all")
    public ResponseEntity<?> findAllCustomers(){
        return ResponseEntity.status(HttpStatus.OK.value()).body(customerService.findAllCustomers());
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerCustomer(@RequestBody @Valid CustomerDTO customerDTO){
        customerService.registerCustomer(customerDTO);
        return ResponseEntity.status(HttpStatus.CREATED.value()).body("Customer registered successfully");
    }

    @PutMapping("/update/my-info/{id}")
    public ResponseEntity<?> updateUserInfoCustomer(@PathVariable Integer id, @AuthenticationPrincipal User user, @RequestBody @Valid CustomerDTO customerDTO){
        customerService.updateUserInfoCustomer(id, customerDTO, user.getId());
        return ResponseEntity.status(HttpStatus.OK.value()).body("Customer updated successfully");
    }

    @DeleteMapping("/delete/my-account/{id}")
    public ResponseEntity<?> deleteCustomer(@PathVariable Integer id, @AuthenticationPrincipal User user){
        customerService.deleteCustomer(id, user.getId());
        return ResponseEntity.status(HttpStatus.OK.value()).body("Customer deleted successfully");
    }

    @DeleteMapping("/delete/customer/{id}")
    public ResponseEntity<?> deleteCustomerByAdmin(@PathVariable Integer id){
        customerService.deleteCustomerByAdmin(id);
        return ResponseEntity.status(HttpStatus.OK.value()).body("Customer deleted successfully");
    }

    @PostMapping("/add-new-account")
    public ResponseEntity<?> addNewAccount(@AuthenticationPrincipal User user){
        customerService.addNewAccount(user.getId());
        return ResponseEntity.status(HttpStatus.OK.value()).body("New account created successfully");
    }

}
