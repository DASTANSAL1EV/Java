package day16;

import java.util.ArrayList;
import java.util.List;
import  java.util.Comparator;

public class Task161Comparator {
    private static List<Book> createBook() {
        List<Book> books = new ArrayList<>();
        books.add(new Book("Clean Code", "Robert Martin", 2008));
        books.add(new Book("Effective Java", "Joshua Bloch", 2018));
        books.add(new Book("Head First Java", "Kathy Sierra", 2005));
        books.add(new Book("Java Concurrency in Practice", "Brian Goetz", 2006));
        return books;
    }

    private static void sortWithAnonymousClass() {
        List<Book> books = createBook();
        books.sort(new Comparator<Book>() {
            @Override
            public int compare(Book a, Book b) {
                return a.getTitle().compareTo(b.getTitle());
            }
        });
        System.out.println("Анонимный класс: " + books);
    }

    private static void sortWithLambda() {
        List<Book> books = createBook();
        books.sort((a, b) -> a.getTitle().compareTo(b.getTitle()));
        System.out.println("Лямбда: " + books);
    }

    private static void sortWithComparing() {
        List<Book> books = createBook();
        books.sort(Comparator.comparing(Book::getTitle));
        System.out.println("Comparator.comparing: " + books);
    }

    private static void sortAdvanced() {
        List<Book> books = createBook();

        books.sort(Comparator.comparing(Book::getYear).reversed());
        System.out.println("По году, по убыванию: " + books);

        books.sort(Comparator.comparing(Book::getAuthor).thenComparing(Book::getTitle));
        System.out.println("По автору, затем по названию: " + books);
    }

    public static void main(String[] args) {
        sortWithAnonymousClass();
        sortWithLambda();
        sortWithComparing();
        sortAdvanced();
    }
}
