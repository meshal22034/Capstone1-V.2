package com.example.Capstone1.Modle;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class MerchantStock {

    @NotEmpty(message = "ID should not be empty")
    private String id;

    @NotEmpty(message = "Productid should be not empty")
    private String productid;

    @NotEmpty(message = "Merchantid should not be empty")
    private String merchantid;

    @NotNull(message = "Stock should not be empty")
    @Min(value = 11, message = "Stock should be more than 10 at start")
    private int stock;

}
