package com.hesias;

import com.hesias.entity.Book;
import com.hesias.repository.BookDataManager;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


@SpringBootApplication
public class Main implements CommandLineRunner {

    private BookDataManager bookDataManager;

    public Main(BookDataManager bookDataManager, AnnotationConfigApplicationContext applicationContext) {
        this.bookDataManager = bookDataManager;
    }

    static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        var book = new Book();
        book.setTitle("Hesias");
        var book2 = new Book();
        book2.setTitle("Hesias2");

        var result = book.equals(book2);
        System.out.println(book);

        bookDataManager.addBook(book);
        bookDataManager.addBook(book2);
        System.out.println(bookDataManager);
        bookDataManager.removeBook(book2);
        System.out.println(bookDataManager);
    }
}
