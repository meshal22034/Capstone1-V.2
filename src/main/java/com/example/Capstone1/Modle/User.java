package com.example.Capstone1.Modle;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class User {

    @NotEmpty(message = "ID should be not empty")
    private String id;

    @NotEmpty(message = "Username should not be empty")
    @Size(min = 6, message = "Username should be more than 5")
    private String username;

    @NotEmpty(message = "password should not be empty")
    @Size(min = 7, message = "password should be more than 6")
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*[0-9]).*$",
            message = "password should contain characters and digits")
    private String password;

    @NotEmpty(message = "Email should be not empty")
    @Email(message = "Email should be valid")
    private String email;

    @NotEmpty(message = "role should not be empty")
    @Pattern(regexp = "^(Admin|Customer)$", message = "Role should be Admin or Customer")
    private String role;

    @NotNull(message = "balance should not be empty")
    @Positive(message = "balance should be positive")
    private double balance;
    private double totalPurchases = 0;

}
