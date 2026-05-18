package com.hesias;

import com.hesias.business.Book;
import com.hesias.data.BookDataManager;
import com.hesias.data.Displayer;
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

   static void main() {
      SpringApplication.run(Main.class, new String[]{});

//        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
//        // to see how IntelliJ IDEA suggests fixing it.
//
//       //new InjectorConfig();
//       //ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
//
//       var book = new Book();
//       book.setTitle("Hesias");
//       var book2 = new Book();
//       book2.setTitle("Hesias2");
//
//       var result = book.equals(book2);
//       System.out.println(book);
//
//       bookDataManager.addBook(book);
//       bookDataManager.addBook(book2);
//       System.out.println(bookDataManager);
//       bookDataManager.removeBook(book2);
//       System.out.println(bookDataManager);
//
//       //var dataManager = (IBookDataManager) Injector.getInstance("IBookDataManager");
//       //var dataManager = context.getBean("dataManager", IBookDataManager.class);
//       //var dataManager2 = context.getBean("dataManager", IBookDataManager.class);
//
//       var displayBook = new Displayer(bookDataManager);
//       displayBook.displayBook(book);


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

       //var dataManager = (IBookDataManager) Injector.getInstance("IBookDataManager");
       //var dataManager = context.getBean("dataManager", IBookDataManager.class);
       //var dataManager2 = context.getBean("dataManager", IBookDataManager.class);

       var displayBook = new Displayer(bookDataManager);
       displayBook.displayBook(book);
   }
}
