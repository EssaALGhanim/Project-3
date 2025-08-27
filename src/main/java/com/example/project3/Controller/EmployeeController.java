package com.example.project3.Controller;

import com.example.project3.DTO.EmployeeDTO;
import com.example.project3.Model.Employee;
import com.example.project3.Model.User;
import com.example.project3.Service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping("/get/all")
    public ResponseEntity<?> findAllEmployees(){
        return ResponseEntity.status(HttpStatus.OK.value()).body(employeeService.findAllEmployees());
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerEmployee(@RequestBody @Valid EmployeeDTO employeeDTO){
        employeeService.registerEmployee(employeeDTO);
        return ResponseEntity.status(HttpStatus.CREATED.value()).body("Employee registered successfully");
    }

    @PutMapping("/update/my-info/{id}")
    public ResponseEntity<?> updateUserInfoEmployee(@PathVariable Integer id, @RequestBody @Valid EmployeeDTO employeeDTO, @AuthenticationPrincipal User user){
        employeeService.updateUserInfoEmployee(id, employeeDTO, user.getId());
        return ResponseEntity.status(HttpStatus.OK.value()).body("Employee updated successfully");
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable Integer id, @RequestBody @Valid EmployeeDTO employeeDTO){
        employeeService.updateEmployee(id, employeeDTO);
        return ResponseEntity.status(HttpStatus.OK.value()).body("Employee updated successfully");
    }

    @DeleteMapping("/delete/my-account/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Integer id, @AuthenticationPrincipal User user){
        employeeService.deleteEmployee(id, user.getId());
        return ResponseEntity.status(HttpStatus.OK.value()).body("Employee deleted successfully");
    }
}
