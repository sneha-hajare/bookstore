package com.example.bookstore.controller;

import com.example.bookstore.model.CartItem;
import com.example.bookstore.model.User;
import com.example.bookstore.repository.UserRepository;
import com.example.bookstore.service.CartItemService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final CartItemService cartItemService;
    private final UserRepository userRepository;

    public CartController(CartItemService cartItemService,
                          UserRepository userRepository) {
        this.cartItemService = cartItemService;
        this.userRepository = userRepository;
    }

    @GetMapping
    public String viewCart(Authentication authentication, Model model) {

        User user = getLoggedInUser(authentication);

        List<CartItem> cartItems =
                cartItemService.getCartItems(user.getId());

        double total = 0;

        for (CartItem item : cartItems) {
            if (item.getBook() != null && item.getBook().getPrice() != null) {
                total += item.getBook().getPrice() * item.getQuantity();
            }
        }

        model.addAttribute("cartItems", cartItems);
        model.addAttribute("total", total);

        return "cart";
    }

    @PostMapping("/add/{bookId}")
    public String addToCart(
            @PathVariable Long bookId,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        cartItemService.addToCart(user.getId(), bookId);

        return "redirect:/cart";
    }

    @PostMapping("/update/{id}")
    public String updateQuantity(
            @PathVariable Long id,
            @RequestParam Integer quantity) {

        cartItemService.updateQuantity(id, quantity);

        return "redirect:/cart";
    }

    @GetMapping("/remove/{id}")
    public String removeFromCart(@PathVariable Long id) {

        cartItemService.removeFromCart(id);

        return "redirect:/cart";
    }

    private User getLoggedInUser(Authentication authentication) {

        String email = authentication.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Logged-in user not found"));
    }
}