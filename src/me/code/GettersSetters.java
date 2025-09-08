package me.code;

import java.util.Date;

public class GettersSetters {

    public static void run() {
        Book book = new Book();

        // System.out.println(book.author);
        System.out.println(book.getAuthor());

        // book.author = "Me";
        book.setAuthor("Me");
    }
}
