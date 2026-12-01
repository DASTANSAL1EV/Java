package day06;

public class Main {
    public static void main(String[] args) {
        Book book1 = new Book("Java", "Alex", 300);
        Book book2 = new Book("Python", "Bob", 500);
        Book book3 = new Book("TypeScript", "Das", 245);

        Reader reader1 = new Reader("Imran", 001);
        Reader reader2 = new Reader("Asan", 002);

        System.out.println(book1);
        System.out.println(book2);
        System.out.println(book3);
        System.out.println(reader1);
        System.out.println(reader2);

//        book1.setPages(10);
    }
}
