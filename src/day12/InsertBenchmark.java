package day12;

import java.util.*;

public class InsertBenchmark {
    static long measure(List<Integer> list, int n) {
        long start = System.nanoTime();
        for (int i = 0; i < n; i++) {
            list.add(0, i);
        }
        return (System.nanoTime() - start) / 1_000_000; // мс
    }

    public static void main(String[] args) {
        int n = 1_000_000;
        System.out.println("ArrayList: " + measure(new ArrayList<>(), n) + "мс");
        System.out.println("LinkedList: " + measure(new ArrayList<>(), n) + "мс");
    }
}
