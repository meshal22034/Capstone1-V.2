package com.example.Capstone1.Controller;

import com.example.Capstone1.Api.ApiResponse;
import com.example.Capstone1.Modle.User;
import com.example.Capstone1.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getUser() {
        return ResponseEntity.status(200).body(userService.getUser());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        userService.addUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("User added successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable String id) {
        if (userService.deleteUser(id)) {
            return ResponseEntity.status(200).body(new ApiResponse("User deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User not found"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable String id, @RequestBody @Valid User user, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }

        if (userService.updateUser(id, user)) {
            return ResponseEntity.status(200).body(new ApiResponse("User updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User not found"));
    }

    @PutMapping("/buy/{userId}/{productId}/{merchantId}")
    public ResponseEntity<?> buyProduct(@PathVariable String userId,
                                        @PathVariable String productId,
                                        @PathVariable String merchantId) {

        if (userService.buyProduct(userId, productId, merchantId)) {
            return ResponseEntity.status(200).body(new ApiResponse("Product purchased successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Purchase failed"));
    }

    @PutMapping("/recharge/{id}/{amount}")
    public ResponseEntity<?> rechargeBalance(@PathVariable String id,
                                             @PathVariable double amount) {

        if (userService.rechargeBalance(id, amount)) {
            return ResponseEntity.status(200).body(new ApiResponse("Balance recharged successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Recharge failed"));
    }

    @PutMapping("/transfer/{senderId}/{receiverId}/{amount}")
    public ResponseEntity<?> transferBalance(@PathVariable String senderId,
                                             @PathVariable String receiverId,
                                             @PathVariable double amount) {

        int result = userService.transferBalance(senderId, receiverId, amount);

        if (result == 1) {
            return ResponseEntity.status(400).body(new ApiResponse("Sender not found"));
        }

        if (result == 2) {
            return ResponseEntity.status(400).body(new ApiResponse("Receiver not found"));
        }

        if (result == 3) {
            return ResponseEntity.status(400).body(new ApiResponse("Cannot transfer balance to yourself"));
        }

        if (result == 4) {
            return ResponseEntity.status(400).body(new ApiResponse("Amount must be greater than zero"));
        }

        if (result == 5) {
            return ResponseEntity.status(400).body(new ApiResponse("Insufficient balance"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Balance transferred successfully"));
    }

    @GetMapping("/membership/{userId}")
    public ResponseEntity<?> getMembership(@PathVariable String userId) {

        int result = userService.getMembership(userId);

        if (result == 0) {
            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
        }

        if (result == 4) {
            return ResponseEntity.status(200).body(new ApiResponse("Platinum Membership"));
        }

        if (result == 3) {
            return ResponseEntity.status(200).body(new ApiResponse("Gold Membership"));
        }

        if (result == 2) {
            return ResponseEntity.status(200).body(new ApiResponse("Silver Membership"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Bronze Membership"));
    }
}
