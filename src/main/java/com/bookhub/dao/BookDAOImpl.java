package com.bookhub.dao;

import com.bookhub.model.Book;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class BookDAOImpl implements BookDAO {

    @Autowired
    private SessionFactory sessionFactory;

    protected Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    @Transactional
    public void saveBook(Book book) {
        getCurrentSession().save(book);
    }

    @SuppressWarnings("unchecked")
    @Override
    @Transactional(readOnly = true)
    public List<Book> listBooks() {
        return getCurrentSession().createQuery("from Book").list();
    }

    @Override
    @Transactional(readOnly = true)
    public Book getBook(Integer id) {
        return getCurrentSession().get(Book.class, id);
    }

    @Override
    @Transactional
    public void updateBook(Book book) {
        getCurrentSession().update(book);
    }

    @Override
    @Transactional
    public void deleteBook(Integer id) {
        Book book = getBook(id);
        if (book != null) {
            getCurrentSession().delete(book);
        }
    }
}