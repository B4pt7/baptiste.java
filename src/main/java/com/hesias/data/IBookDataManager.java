package com.hesias.data;

import com.hesias.business.Book;

import java.util.List;

public interface IBookDataManager {
    List<Book> getBooks();

    void addBook(Book book);

    void removeBook(Book book);
}
