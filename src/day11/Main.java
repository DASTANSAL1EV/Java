package day11;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Box<String> box = new Box<>();
        box.put("Привет");
        System.out.println(box.get());

        Pair<String, Integer> p = new Pair<>("Age", 25);
        System.out.println(p + "->" + p.swap());

        System.out.println(GenericUtils.max(List.of(3, 7, 2)));
        System.out.println(GenericUtils.max(List.of("Apple", "Watermelon", "Cherry")));

        GenericUtils.printAll(List.of(1, "Two", 3.0));
        System.out.println(GenericUtils.sum(List.of(1, 2, 3)));
        System.out.println(GenericUtils.sum(List.of(1.5, 2.5)));
    }
}
