package day16;

import java.util.List;
import java.util.function.Predicate;

public class Task162Predicate {

    public static void main(String[] args) {
        Predicate<Integer> even = n -> n % 2 == 0;
        Predicate<Integer> greaterThan10 = n -> n > 10;

        System.out.println(even.test(4));
        System.out.println(greaterThan10.test(7));

        System.out.println(even.and(greaterThan10).test(12));
        System.out.println(even.or(greaterThan10).test(11));
        System.out.println(even.negate().test(4));

        List<Integer> numbers = List.of(3, 8, 12, 15, 20, 7);

        List<Integer> evenNumbers = numbers.stream().filter(even).toList();
        System.out.println("Чётные: " + evenNumbers);

        List<Integer> bigNumbers = numbers.stream().filter(greaterThan10).toList();
        System.out.println("Больше 10: " + bigNumbers);

        List<Integer> evenAndBig = numbers.stream().filter(even.and(greaterThan10)).toList();
        System.out.println("Чётные и больше 10: " + evenAndBig);

        List<Integer> notEven = numbers.stream().filter(even.negate()).toList();
        System.out.println("Нечётные: " + notEven);
    }
}
