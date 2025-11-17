package com.bookhub.dao;

import com.bookhub.model.Book;

import java.util.List;

public interface BookDAO {
    void saveBook(Book book);
    List<Book> listBooks();
    Book getBook(Integer id);
    void updateBook(Book book);
    void deleteBook(Integer id);
}