package com.example.bookstore.controller;

import com.example.bookstore.model.Book;
import com.example.bookstore.repository.AuthorRepository;
import com.example.bookstore.repository.CategoryRepository;
import com.example.bookstore.repository.ReviewRepository;
import com.example.bookstore.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final AuthorRepository authorRepository;
    private final CategoryRepository categoryRepository;
    private final ReviewRepository reviewRepository;

    public BookController(
            BookService bookService,
            AuthorRepository authorRepository,
            CategoryRepository categoryRepository,
            ReviewRepository reviewRepository) {

        this.bookService = bookService;
        this.authorRepository = authorRepository;
        this.categoryRepository = categoryRepository;
        this.reviewRepository = reviewRepository;
    }

    @GetMapping
    public String getAllBooks(Model model) {

        List<Book> books = bookService.getAllBooks();

        model.addAttribute("books", books);

        return "books";
    }

    @GetMapping("/search")
    public String searchBooks(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            Model model) {

        List<Book> books;

        if (title != null && !title.isBlank()) {

            books = bookService.searchByTitle(title);

        } else if (author != null && !author.isBlank()) {

            books = bookService.searchByAuthor(author);

        } else {

            books = bookService.getAllBooks();
        }

        model.addAttribute("books", books);

        return "books";
    }

    @GetMapping("/{id}")
    public String getBookById(
            @PathVariable Long id,
            Model model) {

        Book book = bookService.getBookById(id)
                .orElseThrow(() ->
                        new RuntimeException("Book not found"));

        model.addAttribute("book", book);

        model.addAttribute(
                "reviews",
                reviewRepository.findByBookOrderByCreatedAtDesc(book)
        );

        return "book-detail";
    }

    @GetMapping("/add")
    public String showAddBookForm(Model model) {

        model.addAttribute("book", new Book());

        model.addAttribute(
                "authors",
                authorRepository.findAll()
        );

        model.addAttribute(
                "categories",
                categoryRepository.findAll()
        );

        return "book-form";
    }

    @GetMapping("/edit/{id}")
    public String showEditBookForm(
            @PathVariable Long id,
            Model model) {

        Book book = bookService.getBookById(id)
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

        return "book-form";
    }

    @PostMapping("/save")
    public String saveBook(@ModelAttribute Book book) {

        bookService.saveBook(book);

        return "redirect:/books";
    }

    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {

        bookService.deleteBook(id);

        return "redirect:/books";
    }

    @GetMapping("/page")
    public String getBooksPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            Model model) {

        Page<Book> bookPage =
                bookService.getBooksPaginated(page, size);

        model.addAttribute(
                "books",
                bookPage.getContent()
        );

        model.addAttribute(
                "currentPage",
                page
        );

        model.addAttribute(
                "totalPages",
                bookPage.getTotalPages()
        );

        return "books";
    }
}