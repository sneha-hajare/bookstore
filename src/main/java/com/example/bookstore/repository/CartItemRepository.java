package com.example.bookstore.repository;

import com.example.bookstore.model.CartItem;
import com.example.bookstore.model.User;
import com.example.bookstore.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    List<CartItem> findByUser(User user);

    Optional<CartItem> findByUserAndBook(User user, Book book);
}