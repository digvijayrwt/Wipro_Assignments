package com.example.ecommerce_app_rest_api.checkout;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/checkout")
public class CheckoutController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/{cartId}")
    public ResponseEntity<String> checkout(@PathVariable String cartId) {
        String result = orderService.checkout(cartId);
        return ResponseEntity.ok(result);
    }
}
