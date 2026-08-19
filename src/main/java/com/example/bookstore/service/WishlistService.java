package com.example.bookstore.service;

import com.example.bookstore.model.Book;
import com.example.bookstore.model.User;
import com.example.bookstore.model.WishlistItem;
import com.example.bookstore.repository.BookRepository;
import com.example.bookstore.repository.UserRepository;
import com.example.bookstore.repository.WishlistItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WishlistService {

    private final WishlistItemRepository wishlistItemRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;

    public WishlistService(
            WishlistItemRepository wishlistItemRepository,
            UserRepository userRepository,
            BookRepository bookRepository) {

        this.wishlistItemRepository = wishlistItemRepository;
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
    }

    public List<WishlistItem> getWishlist(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return wishlistItemRepository.findByUser(user);
    }

    public void addToWishlist(Long userId, Long bookId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() ->
                        new RuntimeException("Book not found"));

        // Don't add the same book twice
        if (wishlistItemRepository
                .findByUserAndBook(user, book)
                .isEmpty()) {

            WishlistItem item = new WishlistItem();

            item.setUser(user);
            item.setBook(book);

            wishlistItemRepository.save(item);
        }
    }

    public void removeFromWishlist(Long id) {

        wishlistItemRepository.deleteById(id);
    }
}