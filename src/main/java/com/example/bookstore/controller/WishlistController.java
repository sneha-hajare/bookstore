package com.example.bookstore.controller;

import com.example.bookstore.model.User;
import com.example.bookstore.repository.UserRepository;
import com.example.bookstore.service.WishlistService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/wishlist")
public class WishlistController {

    private final WishlistService wishlistService;
    private final UserRepository userRepository;

    public WishlistController(
            WishlistService wishlistService,
            UserRepository userRepository) {

        this.wishlistService = wishlistService;
        this.userRepository = userRepository;
    }

    @GetMapping
    public String viewWishlist(
            Authentication authentication,
            Model model) {

        User user = getLoggedInUser(authentication);

        model.addAttribute(
                "wishlistItems",
                wishlistService.getWishlist(user.getId())
        );

        return "wishlist";
    }

    @PostMapping("/add/{bookId}")
    public String addToWishlist(
            @PathVariable Long bookId,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        wishlistService.addToWishlist(user.getId(), bookId);

        return "redirect:/wishlist";
    }

    @GetMapping("/remove/{id}")
    public String removeFromWishlist(
            @PathVariable Long id) {

        wishlistService.removeFromWishlist(id);

        return "redirect:/wishlist";
    }

    private User getLoggedInUser(Authentication authentication) {

        String email = authentication.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Logged-in user not found"));
    }
}