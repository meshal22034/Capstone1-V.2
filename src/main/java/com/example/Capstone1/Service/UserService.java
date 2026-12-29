package com.example.Capstone1.Service;

import com.example.Capstone1.Modle.Merchant;
import com.example.Capstone1.Modle.MerchantStock;
import com.example.Capstone1.Modle.Product;
import com.example.Capstone1.Modle.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor

public class UserService {
    private final ProductService productService;
    private final MerchantStockService merchantStockService;
    private final MerchantService merchantService;

    ArrayList<User> users = new ArrayList<>();

    public ArrayList<User> getUser() {
        return users;
    }

    public void addUser(User user) {
        users.add(user);
    }

    public boolean deleteUser(String id) {
        for (User user : users) {
            if (user.getId().equalsIgnoreCase(id)) {
                users.remove(user);
                return true;
            }
        }
        return false;
    }

    public boolean updateUser(String id, User user) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId().equalsIgnoreCase(id)) {
                users.set(i, user);
                return true;
            }
        }
        return false;
    }

    public boolean buyProduct(String userId, String productId, String merchantId) {

        boolean merchantExists = false;

        for (Merchant merchant : merchantService.getMerchant()) {
            if (merchant.getId().equalsIgnoreCase(merchantId)) {
                merchantExists = true;
                break;
            }
        }

        if (!merchantExists) {
            return false;
        }

        for (User user : users) {
            for (Product product : productService.getproduct()) {
                for (MerchantStock merchantStock : merchantStockService.getMerchantStock()) {

                    if (user.getId().equalsIgnoreCase(userId)
                            && product.getId().equalsIgnoreCase(productId)
                            && merchantStock.getProductid().equalsIgnoreCase(productId)
                            && merchantStock.getMerchantid().equalsIgnoreCase(merchantId)
                            && merchantStock.getStock() > 0
                            && user.getBalance() >= product.getPrice()) {

                        user.setBalance(user.getBalance() - product.getPrice());
                        merchantStock.setStock(merchantStock.getStock() - 1);
                        user.setTotalPurchases(user.getTotalPurchases() + product.getPrice());
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean rechargeBalance(String id, double amount) {
        for (User user : users) {
            if (user.getId().equalsIgnoreCase(id) && amount > 0) {
                user.setBalance(user.getBalance() + amount);
                return true;
            }
        }
        return false;
    }

    public int transferBalance(String senderId, String receiverId, double amount) {

        User sender = null;
        User receiver = null;

        for (User user : users) {
            if (user.getId().equalsIgnoreCase(senderId)) {
                sender = user;
                break;
            }
        }

        if (sender == null) {
            return 1;
        }

        for (User user : users) {
            if (user.getId().equalsIgnoreCase(receiverId)) {
                receiver = user;
                break;
            }
        }

        if (receiver == null) {
            return 2;
        }

        if (senderId.equalsIgnoreCase(receiverId)) {
            return 3;
        }

        if (amount <= 0) {
            return 4;
        }

        if (sender.getBalance() < amount) {
            return 5;
        }

        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

        return 0;
    }

    public int getMembership(String userId) {

        for (User user : users) {
            if (user.getId().equalsIgnoreCase(userId)) {

                if (user.getTotalPurchases() >= 10000) {
                    return 4;
                }

                if (user.getTotalPurchases() >= 5000) {
                    return 3;
                }

                if (user.getTotalPurchases() >= 1000) {
                    return 2;
                }

                return 1;
            }
        }
        return 0;
    }

}
