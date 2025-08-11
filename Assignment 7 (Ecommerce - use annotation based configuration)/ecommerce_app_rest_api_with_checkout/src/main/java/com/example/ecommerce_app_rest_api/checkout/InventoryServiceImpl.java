package com.example.ecommerce_app_rest_api.checkout;

import org.springframework.stereotype.Service;

@Service
public class InventoryServiceImpl implements InventoryService {

    @Override
    public boolean isAvailable(String itemId) {
        if (itemId == null) return false;
        // Simple mock: items ending with "_OUT" are out of stock
        return !itemId.toUpperCase().endsWith("_OUT");
    }
}
