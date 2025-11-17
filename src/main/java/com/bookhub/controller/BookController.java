package com.bookhub.controller;

import com.bookhub.dao.BookDAO;
import com.bookhub.model.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/book")
public class BookController {

    @Autowired
    private BookDAO bookDAO;

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        return "addBook"; // resolved to /WEB-INF/views/addBook.jsp
    }

    @PostMapping("/add")
    public String addBook(@ModelAttribute("book") Book book) {
        bookDAO.saveBook(book);
        return "redirect:/book/list";
    }

    @GetMapping("/list")
    public String listBooks(Model model) {
        model.addAttribute("books", bookDAO.listBooks());
        return "viewBooks"; // resolved to /WEB-INF/views/viewBooks.jsp
    }
}