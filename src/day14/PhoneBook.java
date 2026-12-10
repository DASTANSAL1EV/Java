package day14;

import java.util.Map;
import java.util.Scanner;
import java.util.SortedMap;
import java.util.TreeMap;

public class PhoneBook {
    private final TreeMap<String, String> contacts = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

    public boolean add(String name, String phone) {
        requireNotBlank(name, "Имя");
        requireNotBlank(phone, "Телефон");
        return contacts.putIfAbsent(name.trim(), phone.trim()) == null;
    }

    public String find(String name) {
        return contacts.get(name);
    }

    public SortedMap<String, String> findByPrefix(String prefix) {
        return contacts.subMap(prefix, prefix + Character.MAX_VALUE);
    }

    public boolean remove(String name) {
        return contacts.remove(name) != null;
    }

    public void printAll() {
        if (contacts.isEmpty()) {
            System.out.println("Справочник пуст");
            return;
        }
        for (Map.Entry<String, String> entry : contacts.entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue());
        }
    }

    private static void requireNotBlank(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " не может быть пустым");
        }
    }

    public static void main(String[] args) {
        PhoneBook book = new PhoneBook();
        book.add("Сергей", "+996 555 111 222");
        book.add("Анна", "+996 700 333 444");
        book.add("Алексей", "+996 550 777 888");

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n1 — показать всех, 2 — добавить, 3 — найти, "
                    + "4 — найти по началу имени, 5 — удалить, 0 — выход");
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> book.printAll();
                    case "2" -> {
                        System.out.print("Имя: ");
                        String name = scanner.nextLine();
                        System.out.print("Телефон: ");
                        String phone = scanner.nextLine();
                        System.out.println(book.add(name, phone) ? "Добавлено" : "Такой контакт уже есть");
                    }
                    case "3" -> {
                        System.out.print("Имя: ");
                        String phone = book.find(scanner.nextLine().trim());
                        System.out.println(phone != null ? phone : "Не найдено");
                    }
                    case "4" -> {
                        System.out.print("Начало имени: ");
                        SortedMap<String, String> found = book.findByPrefix(scanner.nextLine().trim());
                        System.out.println(found.isEmpty() ? "Не найдено" : found);
                    }
                    case "5" -> {
                        System.out.print("Имя: ");
                        System.out.println(book.remove(scanner.nextLine().trim()) ? "Удалено" : "Не найдено");
                    }
                    case "0" -> {
                        System.out.println("Пока!");
                        return;
                    }
                    default -> System.out.println("Нет такого пункта");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }
}
