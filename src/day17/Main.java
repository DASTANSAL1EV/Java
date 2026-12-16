package day17;

import java.util.Comparator;
import java.util.List;

public class Main {
    record Book(String title, String author, int year) {}

    public static void main(String[] args) {
        List<Integer> numbers = List.of(5, -2, 8, 5, 1, 12, 8, 3);
        List<String> words = List.of("Дом", "Кот", "Арбуз", "Машина", "Ананас", "Дом");

        System.out.println(numbers.stream().filter(n -> n > 4).toList());

        System.out.println(numbers.stream().map(n -> n * 10));

        System.out.println(words.stream().filter(w -> w.contains("o")).map(String::toUpperCase).toList());

        System.out.println(numbers.stream().distinct().sorted().toList());

        System.out.println(numbers.stream().skip(1).limit(3).toList());

        System.out.println(words.stream().filter(w -> w.endsWith("т")).count());

        System.out.println(numbers.stream().mapToInt(Integer::intValue).sum());
        System.out.println(numbers.stream().mapToInt(Integer::intValue).average().orElse(0));

        System.out.println(words.stream().min(Comparator.comparingInt(String::length)).orElse(""));

        System.out.println(numbers.stream().anyMatch(n -> n > 10));
        System.out.println(numbers.stream().allMatch(n -> n > 0));
        System.out.println(numbers.stream().noneMatch(n -> n == 0));

        List<Book> books = List.of(
                new Book("Мы", "Замятин", 1920),
                new Book("Идиот", "Достоевский", 1869),
                new Book("Белая гвардия", "Булгаков", 1925)
        );

        books.stream().filter(b -> b.year() > 1900)
                .sorted(Comparator.comparing(Book::title))
                .map(Book::title).forEach(System.out::println);
    }
}
