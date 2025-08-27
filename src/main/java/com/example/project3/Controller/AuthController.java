package com.example.project3.Controller;

import com.example.project3.Api.ApiResponse;
import com.example.project3.Model.User;
import com.example.project3.Service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    @GetMapping("/get/all")
    public ResponseEntity<?> findAllUsers(){
        return ResponseEntity.status(HttpStatus.OK.value()).body(authService.findAllUsers());
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody User user){
        authService.registerUser(user);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Admin added successfully"));
    }


}
