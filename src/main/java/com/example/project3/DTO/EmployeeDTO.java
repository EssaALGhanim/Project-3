package com.example.project3.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmployeeDTO {

    @NotEmpty(message = "Username is required")
    @Size(min = 4, max= 10, message = "Username must be between 4 and 10 characters")
    private String username;
    @NotEmpty(message = "Password is required")
    @Size(min = 6, max = 24, message = "Password must be between 6 and 24 characters")
    private String password;
    @NotEmpty(message = "Name is required")
    @Size(min = 2, max = 20, message = "Name must be between 2 and 20 characters")
    private String name;
    @NotEmpty(message = "Email is required")
    @Email(message = "Email is invalid")
    @Size(max = 50, message = "Email must be 50 characters at most")
    private String email;
    @NotEmpty(message = "Role is required")
    @Size(max = 255, message = "Position must be 255 characters at most")
    private String position;
    @NotNull(message = "Salary is required")
    private Double salary;
}
