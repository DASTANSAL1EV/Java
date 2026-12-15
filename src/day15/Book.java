package day15;

import java.util.*;

public class Book implements Comparable<Book> {
    private final String title;
    private final String author;
    private final int year;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String getTitle()  { return title; }
    public String getAuthor() { return author; }
    public int getYear()      { return year; }

    @Override
    public int compareTo(Book other) {          // естественный порядок: по названию
        return this.title.compareTo(other.title);
    }

    @Override
    public String toString() {
        return title + " / " + author + " / " + year;
    }
}
