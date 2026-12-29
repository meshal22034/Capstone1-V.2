package com.example.Capstone1.Controller;

import com.example.Capstone1.Api.ApiResponse;
import com.example.Capstone1.Modle.MerchantStock;
import com.example.Capstone1.Service.MerchantStockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/merchantstock")
@RequiredArgsConstructor
public class MerchantStockController {
    private final MerchantStockService merchantStockService;
    @GetMapping("/get")
    public ResponseEntity<?> getMerchantStock() {
        return ResponseEntity.status(200).body(merchantStockService.getMerchantStock());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchantStock(@RequestBody @Valid MerchantStock merchantStock, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        merchantStockService.addMerchantStock(merchantStock);
        return ResponseEntity.status(200).body(new ApiResponse("MerchantStock added successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchantStock(@PathVariable String id) {
        if (merchantStockService.deleteMerchantStock(id)) {
            return ResponseEntity.status(200).body(new ApiResponse("MerchantStock deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("MerchantStock not found"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchantStock(@PathVariable String id, @RequestBody @Valid MerchantStock merchantStock, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }

        if (merchantStockService.updateMerchantStock(id, merchantStock)) {
            return ResponseEntity.status(200).body(new ApiResponse("MerchantStock updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("MerchantStock not found"));
    }

    @PutMapping("/addstock/{productid}/{merchantid}/{amount}")
    public ResponseEntity<?> addMoreStock(@PathVariable String productid,
                                          @PathVariable String merchantid,
                                          @PathVariable int amount) {

        if (merchantStockService.addMoreStock(productid, merchantid, amount)) {
            return ResponseEntity.status(200).body(new ApiResponse("Stock added successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Stock addition failed"));
    }
}
