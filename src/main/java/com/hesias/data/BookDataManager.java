package com.hesias.data;

import com.hesias.business.Book;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Component
public class BookDataManager implements IBookDataManager {

    private List<Book> books = new ArrayList<>();

    @Override
    public List<Book> getBooks() {
        return books;
    }

    @Override
    public void addBook(Book book){
        books.add(book);
    }

    @Override
    public void removeBook(Book book){
        books.remove(book);
    }

    @Override
    public String toString() {
        String output = "";
        for(var  book : books){
            output += book.getTitle() + "\n";
        };
        return output;
    }
}
