package com.example.PTUD_J2EE_ngay2_2.controller;

import com.example.PTUD_J2EE_ngay2_2.model.Book;
import com.example.PTUD_J2EE_ngay2_2.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public String listBooks(Model model) {
        // Hiển thị danh sách sách
        model.addAttribute("books", bookService.getAllBooks());
        return "books";
    }

    @GetMapping("/add")
    public String addBookForm(Model model) {
        // Hiển thị form thêm sách
        model.addAttribute("book", new Book());
        return "add-book";
    }

    @PostMapping("/add")
    public String addBook(@ModelAttribute Book book) {
        // Thêm sách mới
        bookService.addBook(book);
        return "redirect:/books";
    }

    @GetMapping("/edit/{id}")
    public String editBookForm(@PathVariable Long id, Model model) {
        // Hiển thị form sửa sách
        return bookService.getBookById(id)
                .map(book -> {
                    model.addAttribute("book", book);
                    return "edit-book";
                })
                .orElse("redirect:/books");
    }

    @PostMapping("/edit")
    public String updateBook(@ModelAttribute Book book) {
        // Cập nhật sách
        bookService.updateBook(book);
        return "redirect:/books";
    }

    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        // Xóa sách
        bookService.deleteBook(id);
        return "redirect:/books";
    }
}
