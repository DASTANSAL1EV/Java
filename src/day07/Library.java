package day07;


public class Library {

    public static final int MAX_BOOKS_PER_READER = 3;

    public static boolean canTakeBooks(int currentBooks, int newBooks) {

        return currentBooks + newBooks <= MAX_BOOKS_PER_READER;
    }
}

