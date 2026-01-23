package com.liosaloon.controller;

import com.liosaloon.model.Product;
import com.liosaloon.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Controller
public class HomeController {

    @Autowired
    private ProductService productService;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/services")
    public String services() {
        return "services";
    }

    @GetMapping("/booking")
    public String booking() {
        return "booking";
    }

    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }

    @GetMapping("/reviews")
    public String reviews() {
        return "reviews";
    }

    @GetMapping("/products")
    public String products(Model model) {
        List<Product> products = productService.getAllProducts();
        Map<String, List<Product>> productsByCategory = new LinkedHashMap<>();

        if (products != null) {
            for (Product product : products) {
                if (product == null) {
                    continue;
                }
                String status = product.getStatus();
                if (status != null && !status.isBlank() && !"ACTIVE".equalsIgnoreCase(status)) {
                    continue;
                }
                String category = product.getCategory();
                if (category == null || category.isBlank()) {
                    category = "Other";
                }
                String normalized = category.trim().toLowerCase();
                String key;
                if (normalized.contains("kit")) {
                    key = "Beauty Kits";
                } else if (normalized.contains("serum")) {
                    key = "Face Serums";
                } else if (normalized.contains("makeup")) {
                    key = "Makeup";
                } else if (normalized.contains("hair")) {
                    key = "Hair Care";
                } else if (normalized.contains("skin")) {
                    key = "Skincare";
                } else {
                    key = "Other";
                }
                productsByCategory.computeIfAbsent(key, k -> new java.util.ArrayList<>()).add(product);
            }
        }

        model.addAttribute("productsByCategory", productsByCategory);
        return "products";
    }

    @GetMapping("/shopping-cart")
    public String shoppingCart() {
        return "shopping-cart";
    }

    @GetMapping("/checkout")
    public String checkout() {
        return "checkout";
    }

}
