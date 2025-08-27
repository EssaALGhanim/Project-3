package com.example.project3.Controller;

import com.example.project3.Model.Customer;
import com.example.project3.Model.User;
import com.example.project3.Service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/account")
public class AccountController {

    private final AccountService accountService;

    @GetMapping("/get/all")
    public ResponseEntity<?> findAllAccounts(){
        return ResponseEntity.status(HttpStatus.OK.value()).body(accountService.findAllAccounts());
    }

    @GetMapping("/get/my-accounts")
    public ResponseEntity<?> findAllMyAccounts(@AuthenticationPrincipal User user){
        return ResponseEntity.status(HttpStatus.OK.value()).body(accountService.findAllMyAccounts(user.getId() ));
    }

    @GetMapping("/get/account/{id}")
    public ResponseEntity<?> findAccountById(@PathVariable Integer id, @AuthenticationPrincipal User user){
        return ResponseEntity.status(HttpStatus.OK.value()).body(accountService.findAccountById(id, user.getId()));
    }

    @DeleteMapping("/delete/my-account/{id}")
    public ResponseEntity<?> deleteMyAccount(@PathVariable Integer id, @AuthenticationPrincipal User user){
        accountService.deleteMyAccount(id, user.getId());
        return ResponseEntity.status(HttpStatus.OK.value()).body("Account deleted successfully");
    }

    @DeleteMapping("/delete/account/{id}")
    public ResponseEntity<?> deleteAccount(@PathVariable Integer id){
        accountService.deleteAccount(id);
        return ResponseEntity.status(HttpStatus.OK.value()).body("Account deleted successfully");
    }

    @PutMapping("/activate/account/{id}")
    public ResponseEntity<?> activateAccountByAdmin(@PathVariable Integer id){
        accountService.activateAccountByAdmin(id);
        return ResponseEntity.status(HttpStatus.OK.value()).body("Account activated successfully");
    }

    @PutMapping("/ban/account/{id}")
    public ResponseEntity<?> banAccountByAdmin(@PathVariable Integer id){
        accountService.banAccountByAdmin(id);
        return ResponseEntity.status(HttpStatus.OK.value()).body("Account banned successfully");
    }

    @PutMapping("/deposit/{accountNumber}/")
    public ResponseEntity<?> deposit(@PathVariable String accountNumber, @AuthenticationPrincipal User user, @RequestParam Double amount){
        accountService.deposit(accountNumber,user.getId(), amount);
        return ResponseEntity.status(HttpStatus.OK.value()).body("Deposited successfully");
    }

    @PutMapping("/withdraw/{accountNumber}/")
    public ResponseEntity<?> withdraw(@PathVariable String accountNumber,@AuthenticationPrincipal User user, @RequestParam Double amount){
        accountService.withdraw(accountNumber,user.getId(), amount);
        return ResponseEntity.status(HttpStatus.OK.value()).body("Withdrawn successfully");
    }

    @PutMapping("/transfer/from/{accountNumber}/to/{targetAccountNumber}/")
    public ResponseEntity<?> transfer(@PathVariable String accountNumber,@AuthenticationPrincipal User user, @RequestParam Double amount, @PathVariable String targetAccountNumber){
        accountService.transfer(accountNumber,user.getId(), amount, targetAccountNumber);
        return ResponseEntity.status(HttpStatus.OK.value()).body("Transferred successfully");
    }




}
