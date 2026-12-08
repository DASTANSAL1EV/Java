package day12;

import java.util.*;

public class RemoveEven {
    public static void main(String[] args) {
        List<Integer> a = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9));
        List<Integer> b = new ArrayList<>(a);

        Iterator<Integer> it = a.iterator();
        while (it.hasNext()) {
            if (it.next() % 2 == 0) it.remove();
        }

        b.removeIf(n -> n % 2 == 0);

        System.out.println(a);
        System.out.println(b);
    }
}
