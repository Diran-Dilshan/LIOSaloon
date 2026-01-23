package com.liosaloon.controller;

import com.liosaloon.model.Booking;
import com.liosaloon.model.Product;
import com.liosaloon.service.BookingService;
import com.liosaloon.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Base64;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private ProductService productService;

    @GetMapping("/dashboard")
    public String adminDashboard(Model model) {
        List<Booking> allBookings = bookingService.getAllBookings();
        
        // Dashboard statistics
        long totalBookings = allBookings.size();
        long pendingBookings = allBookings.stream()
                .filter(b -> "PENDING".equalsIgnoreCase(b.getStatus()))
                .count();
        long confirmedBookings = allBookings.stream()
                .filter(b -> "CONFIRMED".equalsIgnoreCase(b.getStatus()))
                .count();
        long completedBookings = allBookings.stream()
                .filter(b -> "COMPLETED".equalsIgnoreCase(b.getStatus()))
                .count();
        
        model.addAttribute("totalBookings", totalBookings);
        model.addAttribute("pendingBookings", pendingBookings);
        model.addAttribute("confirmedBookings", confirmedBookings);
        model.addAttribute("completedBookings", completedBookings);
        model.addAttribute("recentBookings", allBookings.stream().limit(5).toList());
        
        return "admin/dashboard";
    }

    @GetMapping("/bookings")
    public String manageBookings(Model model) {
        List<Booking> bookings = bookingService.getAllBookings();
        model.addAttribute("bookings", bookings);
        return "admin/bookings";
    }

    @GetMapping("/bookings/service")
    public String manageServiceBookings(Model model) {
        List<Booking> bookings = bookingService.getAllBookings();
        model.addAttribute("bookings", bookings);
        return "admin/service-bookings";
    }

    @GetMapping("/bookings/product")
    public String manageProductBookings(Model model) {
        List<Booking> bookings = bookingService.getAllBookings();
        model.addAttribute("bookings", bookings);
        return "admin/product-bookings";
    }

    @GetMapping("/payments")
    public String managePayments(Model model) {
        List<Booking> bookings = bookingService.getAllBookings();
        model.addAttribute("bookings", bookings);
        return "admin/payments";
    }

    @GetMapping("/payments/card")
    public String cardPayments(Model model) {
        List<Booking> bookings = bookingService.getAllBookings();
        model.addAttribute("bookings", bookings);
        model.addAttribute("paymentCategory", "All");
        model.addAttribute("paymentMethod", "Card");
        return "admin/card-payments";
    }

    @GetMapping("/payments/bank")
    public String bankPayments(Model model) {
        List<Booking> bookings = bookingService.getAllBookings();
        model.addAttribute("bookings", bookings);
        model.addAttribute("paymentCategory", "All");
        model.addAttribute("paymentMethod", "Bank");
        return "admin/bank-payments";
    }

    @GetMapping("/payments/services/card")
    public String serviceCardPayments(Model model) {
        List<Booking> bookings = bookingService.getAllBookings();
        model.addAttribute("bookings", bookings);
        model.addAttribute("paymentCategory", "Service");
        model.addAttribute("paymentMethod", "Card");
        return "admin/card-payments";
    }

    @GetMapping("/payments/services/bank")
    public String serviceBankPayments(Model model) {
        List<Booking> bookings = bookingService.getAllBookings();
        model.addAttribute("bookings", bookings);
        model.addAttribute("paymentCategory", "Service");
        model.addAttribute("paymentMethod", "Bank");
        return "admin/bank-payments";
    }

    @GetMapping("/payments/products/card")
    public String productCardPayments(Model model) {
        List<Booking> bookings = bookingService.getAllBookings();
        model.addAttribute("bookings", bookings);
        model.addAttribute("paymentCategory", "Product");
        model.addAttribute("paymentMethod", "Card");
        return "admin/card-payments";
    }

    @GetMapping("/payments/products/bank")
    public String productBankPayments(Model model) {
        List<Booking> bookings = bookingService.getAllBookings();
        model.addAttribute("bookings", bookings);
        model.addAttribute("paymentCategory", "Product");
        model.addAttribute("paymentMethod", "Bank");
        return "admin/bank-payments";
    }

    @GetMapping("/users")
    public String manageUsers(Model model) {
        List<Booking> bookings = bookingService.getAllBookings();
        // Extract unique users from bookings
        model.addAttribute("bookings", bookings);
        return "admin/users";
    }

    @GetMapping("/products")
    public String manageProducts(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        model.addAttribute("product", new Product());
        return "admin/products";
    }

    @GetMapping("/services")
    public String manageServices() {
        return "admin/services";
    }

    @PostMapping("/products")
    public String addProduct(@ModelAttribute Product product,
                             @RequestParam(value = "imageFile", required = false) MultipartFile imageFile) {
        if (imageFile != null && !imageFile.isEmpty()) {
            try {
                String contentType = imageFile.getContentType() != null ? imageFile.getContentType() : "image/png";
                String base64 = Base64.getEncoder().encodeToString(imageFile.getBytes());
                product.setImageUrl("data:" + contentType + ";base64," + base64);
            } catch (Exception ignored) {
                // Fallback to imageUrl field if upload fails
            }
        }
        productService.createProduct(product);
        return "redirect:/admin/products";
    }

    @PostMapping("/products/{id}/delete")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "redirect:/admin/products";
    }

    @PostMapping("/bookings/{id}/status")
    public String updateBookingStatus(@PathVariable Long id, @RequestParam String status) {
        bookingService.updateBookingStatus(id, status);
        return "redirect:/admin/bookings";
    }

    @DeleteMapping("/bookings/{id}")
    public String deleteBooking(@PathVariable Long id) {
        bookingService.deleteBooking(id);
        return "redirect:/admin/bookings";
    }
}
