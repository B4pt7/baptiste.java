package com.hesias.repository;

import com.hesias.entity.Book;

import java.util.List;

public interface IBookDataManager {
    List<Book> getBooks();

    void addBook(Book book);

    void removeBook(Book book);
}
