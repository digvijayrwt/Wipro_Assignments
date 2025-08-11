package com.example.ecommerce_app_rest_api.checkout;

import org.springframework.stereotype.Component;

@Component
public class CartValidatorImpl implements CartValidator {

    @Override
    public boolean validateCart(String cartId) {
        if (cartId == null) return false;
        // Simple rule: cartId must start with CART
        return cartId.toUpperCase().startsWith("CART");
    }
}
