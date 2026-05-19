package com.hesias;

import com.hesias.entity.Book;
import com.hesias.entity.Library;
import com.hesias.repository.BookRepository;
import com.hesias.repository.LibraryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class Main implements CommandLineRunner {

    private final BookRepository bookRepository;
    private final LibraryRepository libraryRepository;

    public Main(BookRepository bookRepository, LibraryRepository libraryRepository) {
        this.bookRepository = bookRepository;
        this.libraryRepository = libraryRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Override
    public void run(String... args) {
        var book1 = new Book();
        book1.setTitle("Clean Code");

        var book2 = new Book();
        book2.setTitle("Effective Java");

        var library = new Library();
        library.setName("City Library");
        book1.setLibrary(library);
        book2.setLibrary(library);
        library.setBooks(List.of(book1, book2));

        libraryRepository.save(library);

        System.out.println("All libraries: " + libraryRepository.findAll());
        System.out.println("All books:     " + bookRepository.findAll());

        bookRepository.delete(book2);
        System.out.println("After deleting book2: " + bookRepository.findAll());
    }
}
