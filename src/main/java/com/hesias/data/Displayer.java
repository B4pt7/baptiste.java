package com.hesias.data;

import com.hesias.business.Book;

public class Displayer {
    private IBookDataManager bookDataManager;

    public Displayer(IBookDataManager bookDataManager) {
        this.bookDataManager = bookDataManager;
    }

    public void displayBook(Book book) {
        System.out.println(bookDataManager.getBooks().toString());
    }
}
