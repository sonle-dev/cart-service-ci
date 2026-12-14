package com.quickbite.cart;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class CartController {

    @GetMapping("/api/cart/health")
    public Map<String, String> health() {
        return Map.of("service", "cart-service", "status", "UP");
    }
}
