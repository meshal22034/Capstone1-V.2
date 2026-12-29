package com.example.Capstone1.Controller;

import com.example.Capstone1.Api.ApiResponse;
import com.example.Capstone1.Modle.Product;
import com.example.Capstone1.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor

public class ProductController {
    private final ProductService productService;

    @GetMapping("/get")
    public ResponseEntity<?> getProduct() {
        return ResponseEntity.status(200).body(productService.getproduct());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addProduct(@RequestBody @Valid Product product, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        productService.addProduct(product);
        return ResponseEntity.status(200).body(new ApiResponse("Product added successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable String id) {
        if (productService.deleteProduct(id)) {
            return ResponseEntity.status(200).body(new ApiResponse("Product deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable String id, @RequestBody @Valid Product product, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        if (productService.updateProduct(id, product)) {
            return ResponseEntity.status(200).body(new ApiResponse("Product updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
    }

    @PutMapping("/discount/{id}/{discount}")
    public ResponseEntity<?> applyDiscount(@PathVariable String id,
                                           @PathVariable double discount) {

        if (productService.applyDiscount(id, discount)) {
            return ResponseEntity.status(200).body(new ApiResponse("Discount applied successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Discount failed"));
    }

    @GetMapping("/price/{minPrice}/{maxPrice}")
    public ResponseEntity<?> getProductsByPrice(@PathVariable double minPrice,
                                                @PathVariable double maxPrice) {

        return ResponseEntity.status(200).body(productService.getProductsByPrice(minPrice, maxPrice));
    }

}


