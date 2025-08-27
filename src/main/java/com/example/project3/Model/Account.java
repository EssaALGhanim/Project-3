package com.example.project3.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Account number is required")
    @Pattern(regexp = "^\\d{4}-\\d{4}-\\d{4}-\\d{4}$", message = "Account number must in the following format: XXXX-XXXX-XXXX-XXXX")
    @Column(columnDefinition = "VARCHAR(19) unique")
    private String accountNumber;

    @NotNull(message = "Balance is required")
    @PositiveOrZero(message = "Balance must be a non-negative number")
    @Column(columnDefinition = "DOUBLE")
    private Double balance;

    @Column(columnDefinition = "BOOLEAN")
    private Boolean isActive;

    @ManyToOne
    @JsonIgnore
    private Customer customer;
}
