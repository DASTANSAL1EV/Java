package day16;

import java.util.Map;

public class Task164CalculatorDemo {

    public static void main(String[] args) {
        Calculator add = (a, b) -> a + b;
        Calculator subtract = (a, b) -> a - b;
        Calculator multiply = (a, b) -> a * b;
        Calculator divide = (a, b) -> {
            if (b == 0) {
                throw new IllegalArgumentException("Деление на ноль");
            }
            return a / b;
        };

        System.out.println(add.apply(10, 5));
        System.out.println(subtract.apply(10, 5));
        System.out.println(multiply.apply(10, 5));
        System.out.println(divide.apply(10, 5));
        System.out.println(divide.apply(7, 2));

        Map<String, Calculator> operations = Map.of(
                "+", add,
                "-", subtract,
                "*", multiply,
                "/", divide
        );
        System.out.println(operations.get("*").apply(6, 7));
    }
}
