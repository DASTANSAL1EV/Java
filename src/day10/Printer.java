package day10;

import java.util.List;

public class Printer {
    public static void printAll(List<?> list) {
        if (list.isEmpty()) {
            System.out.println("пусто");
            return;
        }
        for (Object o : list) {
            System.out.println(" - " + o);
        }
    }
}
