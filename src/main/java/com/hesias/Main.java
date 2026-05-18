package com.hesias;

import com.hesias.business.Book;
import com.hesias.data.BookDataManager;
import com.hesias.data.Displayer;
import com.hesias.data.IBookDataManager;
import com.hesias.utils.AppConfig;
import com.hesias.utils.Injector;
import com.hesias.utils.InjectorConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

       //new InjectorConfig();
       ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

       var book = new Book();
       book.setTitle("Hesias");
       var book2 = new Book();
       book2.setTitle("Hesias2");

       var result = book.equals(book2);
       System.out.println(book);

       var bookDataManager = context.getBean("dataManager", IBookDataManager.class);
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
