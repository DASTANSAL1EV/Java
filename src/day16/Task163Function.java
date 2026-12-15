package day16;

import java.util.function.Function;

public class Task163Function {

    public static void main(String[] args) {

        Function<String, Integer> length = s -> s.length();

        System.out.println(length.apply("hello"));

        Function<Integer, Integer> square = x -> x * x;

        Function<String, Integer> lengthSquared = length.andThen(square);
        System.out.println(lengthSquared.apply("hello"));

        Function<String, Integer> sameThing = square.compose(length);
        System.out.println(sameThing.apply("hello"));
    }
}
