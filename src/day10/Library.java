package day10;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private final Book[] books = new Book[100];
    private int count = 0;

    public boolean addBook(Book book) {
        if (count >= books.length) return false;
        books[count++] = book;
        return true;
    }

    public void printAll() {
        if (count == 0) {
            System.out.println("Библиотека пуста");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + books[i]);
        }
    }

    public Box<Book> find(String title) {
        for (int i = 0; i < count; i++) {
            if (books[i].getTitle().equalsIgnoreCase(title)) {
                return new Box<>(books[i]);
            }
        }
        return new Box<>(null);
    }

    public void issue(String title) throws BookAlreadyIssuedException {
        Book b = find(title).get();
        if (b == null) {
            System.out.println("Книга не найдена");
            return;
        }
        if (b.isIssued()) throw new BookAlreadyIssuedException(title);
        b.setIssued(true);
        System.out.println("Выдана: " + title);
    }

    public void giveBack(String title) {
        Book b = find(title).get();
        if (b == null) {
            System.out.println("Книга не найдена");
        } else if (!b.isIssued()) {
            System.out.println("Эта книга и так в библиотеке");
        } else {
            b.setIssued(false);
            System.out.println("Возвращена: " + title);
        }
    }

    public List<String> availableTitles() {
        List<String> result = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            if (!books[i].isIssued()) result.add(books[i].getTitle());
        }
        return result;
    }

    public Pair<Integer, Integer> stats() {
        int issued = 0;
        for (int i = 0; i < count; i++) {
            if (books[i].isIssued()) issued++;
        }
        return new Pair<>(count, issued);
    }
}