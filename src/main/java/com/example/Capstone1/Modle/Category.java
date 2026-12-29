package com.example.Capstone1.Modle;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Category {

    @NotEmpty(message = "ID should not be empty")
    private String id;

    @NotEmpty(message = "Name should not be empty")
    @Size(min = 4,message = "name should be more than 3")
    private String name;



}
