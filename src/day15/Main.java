package day15;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Book> books = new ArrayList<>(List.of(
                new Book("Война и мир", "Толстой", 1869),
                new Book("Анна Каренина", "Толстой", 1877),
                new Book("Преступление и наказание", "Достоевский", 1866)
        ));

        Collections.sort(books);                 // Comparable: по названию
        System.out.println("По названию:");
        books.forEach(System.out::println);

        Comparator<Book> byAuthorThenYear = Comparator
                .comparing(Book::getAuthor)
                .thenComparing(Book::getYear);   // при равных авторах — по году

        books.sort(byAuthorThenYear);
        System.out.println("\nПо автору, затем по году:");
        books.forEach(System.out::println);
    }
}