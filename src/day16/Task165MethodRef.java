package day16;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class Task165MethodRef {

    public static void main(String[] args) {

        Function<String, String> upper = String::toUpperCase;
        System.out.println(upper.apply("java"));

        Consumer<String> printer = System.out::println;
        printer.accept("привет");

        Function<Book, String> titleGetter = Book::getTitle;
        Book book = new Book("Effective Java", "Joshua Bloch", 2018);
        System.out.println(titleGetter.apply(book));

        Supplier<List<String>> listFactory = ArrayList::new;
        List<String> newList = listFactory.get();
        newList.add("элемент");
        System.out.println(newList);

        List<Book> books = List.of(
                new Book("Clean Code", "Robert Martin", 2008),
                new Book("Effective Java", "Joshua Bloch", 2018)
        );
        books.stream()
                .map(Book::getTitle)
                .map(String::toUpperCase)
                .forEach(System.out::println);
    }
}
