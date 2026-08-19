package com.example.bookstore.repository;

import com.example.bookstore.model.WishList;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WishlistRepository extends JpaRepository<WishList, Long> {
}