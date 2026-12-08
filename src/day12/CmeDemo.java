package day12;

import java.util.*;

public class CmeDemo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9));

        try {
            for (Integer n : list) {
                if (n % 2 == 0);
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Поймали CME: " + e);
        }

        list.removeIf(n -> n % 2 == 0);
        System.out.println(list);
    }
}
