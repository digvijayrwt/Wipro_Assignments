package com.example.ecommerce_app_rest_api.checkout;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private CartValidator cartValidator;

    @Autowired
    private InventoryService inventoryService;

    // mock carts
    private static final Map<String, List<String>> CARTS = new HashMap<>();

    static {
        CARTS.put("CART001", Arrays.asList("ITEM1", "ITEM2"));
        CARTS.put("CART002", Arrays.asList("ITEM3", "ITEM4"));
        CARTS.put("CART003", Arrays.asList("ITEM_OUT", "ITEM2")); // contains out of stock
    }

    @Override
    public String checkout(String cartId) {
        if (!cartValidator.validateCart(cartId)) {
            return "Cart is invalid";
        }

        List<String> items = CARTS.get(cartId);
        if (items == null || items.isEmpty()) {
            return "Cart is invalid";
        }

        for (String item : items) {
            if (!inventoryService.isAvailable(item)) {
                return "Item out of stock";
            }
        }

        // Place order (mock)
        return "Checkout successful for " + cartId;
    }
}
