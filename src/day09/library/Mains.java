package day09.library;

import java.util.Scanner;
public class Mains {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner in = new Scanner(System.in);

        while (true) {
            System.out.println("\n1 - добавить, 2 - выдать, 3 - вернуть, 4 - список, 0 - выход");
            String choice = in.nextLine();

            try {
                switch (choice) {
                    case "1" -> {
                        System.out.print("Название: ");
                        String title = in.nextLine();
                        System.out.print("Автор: ");
                        String author = in.nextLine();
                        library.addBook(new Book(title, author));
                    }
                    case "2" -> {
                        System.out.print("Название: ");
                        library.issueBook(in.nextLine());
                        System.out.println("Выдано");
                    }
                    case "3" -> {
                        System.out.print("Название: ");
                        library.returnBook(in.nextLine());
                        System.out.println("Возвращено");
                    }
                    case "4" -> library.getBooks().forEach(System.out::println);
                    case "0" -> { return; }
                    default -> System.out.println("Неизвестная команда");
                }
            } catch (BookAlreadyIssuedException | IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }
}