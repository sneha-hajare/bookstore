package com.example.bookstore.controller;

import com.example.bookstore.model.Book;
import com.example.bookstore.repository.AuthorRepository;
import com.example.bookstore.repository.BookRepository;
import com.example.bookstore.repository.CategoryRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/books")
public class AdminBookController {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final CategoryRepository categoryRepository;

    public AdminBookController(
            BookRepository bookRepository,
            AuthorRepository authorRepository,
            CategoryRepository categoryRepository) {

        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.categoryRepository = categoryRepository;
    }

    @GetMapping
    public String books(Model model) {

        model.addAttribute("books", bookRepository.findAll());

        return "admin-books";
    }

    @GetMapping("/add")
    public String addBookForm(Model model) {

        model.addAttribute("book", new Book());

        model.addAttribute(
                "authors",
                authorRepository.findAll()
        );

        model.addAttribute(
                "categories",
                categoryRepository.findAll()
        );

        return "admin-book-form";
    }

    @PostMapping("/save")
    public String saveBook(@ModelAttribute Book book) {

        bookRepository.save(book);

        return "redirect:/admin/books";
    }

    @GetMapping("/edit/{id}")
    public String editBook(
            @PathVariable Long id,
            Model model) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Book not found"));

        model.addAttribute("book", book);

        model.addAttribute(
                "authors",
                authorRepository.findAll()
        );

        model.addAttribute(
                "categories",
                categoryRepository.findAll()
        );

        return "admin-book-form";
    }

    @GetMapping("/delete/{id}")
    public String deleteBook(
            @PathVariable Long id) {

        bookRepository.deleteById(id);

        return "redirect:/admin/books";
    }
    @GetMapping("/inventory")
    public String inventory(Model model) {

        model.addAttribute("books", bookRepository.findAll());

        return "admin-inventory";
    }
}