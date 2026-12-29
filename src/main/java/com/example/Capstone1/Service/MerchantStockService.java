package com.example.Capstone1.Service;
import com.example.Capstone1.Modle.MerchantStock;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class MerchantStockService {
    ArrayList<MerchantStock> merchantStocks = new ArrayList<>();

    public ArrayList<MerchantStock> getMerchantStock() {
        return merchantStocks;
    }

    public void addMerchantStock(MerchantStock merchantStock) {
        merchantStocks.add(merchantStock);
    }

    public boolean deleteMerchantStock(String id) {
        for (MerchantStock merchantStock : merchantStocks) {
            if (merchantStock.getId().equalsIgnoreCase(id)) {
                merchantStocks.remove(merchantStock);
                return true;
            }
        }
        return false;
    }

    public boolean updateMerchantStock(String id, MerchantStock merchantStock) {
        for (int i = 0; i < merchantStocks.size(); i++) {
            if (merchantStocks.get(i).getId().equalsIgnoreCase(id)) {
                merchantStocks.set(i, merchantStock);
                return true;
            }
        }
        return false;
    }
    public boolean addMoreStock(String productid, String merchantid, int amount) {
        for (MerchantStock merchantStock : merchantStocks) {
            if (merchantStock.getProductid().equalsIgnoreCase(productid)
                    && merchantStock.getMerchantid().equalsIgnoreCase(merchantid)
                    && amount > 0) {

                merchantStock.setStock(merchantStock.getStock() + amount);
                return true;
            }
        }
        return false;
    }
}
