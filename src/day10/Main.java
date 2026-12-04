package day10;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        FileLoader.load("books.txt", library);

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1) Добавить книгу");
            System.out.println("2) Список книг");
            System.out.println("3) Выдать книгу");
            System.out.println("4) Вернуть книгу");
            System.out.println("5) Выход");
            System.out.println("6) Процент выданных книг");
            System.out.println("7) Свободные книги");
            System.out.print("Выбор: ");

            int choice;
            try {
                choice = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Введите число от 1 до 7");
                sc.nextLine();
                continue;
            }

            switch (choice) {
                case 1 -> {
                    System.out.print("Название: ");
                    String title = sc.nextLine();
                    System.out.print("Автор: ");
                    String author = sc.nextLine();
                    if (!library.addBook(new Book(title, author))) {
                        System.out.println("Нет места для новых книг");
                    }
                }
                case 2 -> library.printAll();
                case 3 -> {
                    System.out.print("Название: ");
                    try {
                        library.issue(sc.nextLine());
                    } catch (BookAlreadyIssuedException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case 4 -> {
                    System.out.print("Название: ");
                    library.giveBack(sc.nextLine());
                }
                case 5 -> {
                    System.out.println("До свидания!");
                    sc.close();
                    return;
                }
                case 6 -> {
                    Pair<Integer, Integer> stats = library.stats();
                    try {
                        int percent = Calculator.divide(stats.getValue() * 100, stats.getKey());
                        System.out.println("Выдано " + stats.getValue() + " из " + stats.getKey() + " (" + percent + "%)");
                    } catch (ArithmeticException e) {
                        System.out.println("Ошибка: в библиотеке нет книг, делить на ноль нельзя");
                    }
                }
                case 7 -> {
                    System.out.println("Свободные книги:");
                    Printer.printAll(library.availableTitles());
                }
                default -> System.out.println("Нет такого пункта");
            }
        }
    }
}