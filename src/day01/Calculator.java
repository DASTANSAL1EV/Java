package day01;

import java.util.Locale;
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        System.out.print("Введите первое число: ");
        double a = scanner.nextDouble();

        System.out.print("Введите операцию (+, -, *, /): ");
        String op = scanner.next();

        System.out.print("Введите второе число: ");
        double b = scanner.nextDouble();

        double result;
        switch (op) {
            case "+" -> result = a + b;
            case "-" -> result = a - b;
            case "*" -> result = a * b;
            case "/" -> {
                if (b == 0) {
                    System.out.println("Ошибка: деление на ноль");
                    return;
                }
                result = a / b;
            }
            default -> {
                System.out.println("Неизвестная операция");
                return;
            }
        }

        System.out.println("Результат: " + result);
    }
}