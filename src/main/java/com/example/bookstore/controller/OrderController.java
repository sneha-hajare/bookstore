package com.example.bookstore.controller;

import com.example.bookstore.model.Order;
import com.example.bookstore.model.User;
import com.example.bookstore.repository.UserRepository;
import com.example.bookstore.service.OrderService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;
    private final UserRepository userRepository;

    public OrderController(
            OrderService orderService,
            UserRepository userRepository) {

        this.orderService = orderService;
        this.userRepository = userRepository;
    }

    // ==============================
    // CHECKOUT PAGE
    // ==============================

    @GetMapping("/checkout")
    public String checkoutPage(
            Authentication authentication,
            Model model) {

        return "checkout";
    }

    // ==============================
    // PLACE ORDER
    // ==============================

    @PostMapping("/place")
    public String placeOrder(
            @RequestParam String shippingAddress,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        Order order = orderService.placeOrder(
                user.getId(),
                shippingAddress
        );

        return "redirect:/orders/confirmation/" + order.getId();
    }

    // ==============================
    // ORDER CONFIRMATION
    // ==============================

    @GetMapping("/confirmation/{id}")
    public String confirmation(
            @PathVariable Long id,
            Authentication authentication,
            Model model) {

        User user = getLoggedInUser(authentication);

        List<Order> orders =
                orderService.getOrders(user.getId());

        Order order = orders.stream()
                .filter(o -> o.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));

        model.addAttribute("order", order);

        return "order-confirmation";
    }

    // ==============================
    // ORDER HISTORY
    // ==============================

    @GetMapping
    public String orderHistory(
            Authentication authentication,
            Model model) {

        User user = getLoggedInUser(authentication);

        List<Order> orders =
                orderService.getOrders(user.getId());

        model.addAttribute("orders", orders);

        return "orders";
    }

    // ==============================
    // GET LOGGED-IN USER
    // ==============================

    private User getLoggedInUser(
            Authentication authentication) {

        String email = authentication.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Logged-in user not found"));
    }
}