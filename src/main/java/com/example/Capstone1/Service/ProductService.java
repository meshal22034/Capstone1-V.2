package com.example.Capstone1.Service;


import com.example.Capstone1.Modle.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service

public class ProductService {
    ArrayList<Product> products = new ArrayList<>();

    public ArrayList<Product> getproduct() {
        return products;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public boolean deleteProduct(String id) {
        for (Product product : products) {
            if (product.getId().equalsIgnoreCase(id)) {
                products.remove(product);
                return true;
            }
        }
        return false;
    }

    public boolean updateProduct(String id, Product product) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equalsIgnoreCase(id)) {
                products.set(i, product);
                return true;
            }
        }
        return false;
    }

    public boolean applyDiscount(String id, double discount) {
        for (Product product : products) {
            if (product.getId().equalsIgnoreCase(id)
                    && discount > 0 && discount < 100) {
                product.setPrice(product.getPrice() - (product.getPrice() * discount / 100));
                return true;
            }
        }
        return false;
    }

    public ArrayList<Product> getProductsByPrice(double minPrice, double maxPrice) {
        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {
            if (product.getPrice() >= minPrice && product.getPrice() <= maxPrice) {
                result.add(product);
            }
        }
        return result;
    }


}

