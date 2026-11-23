//это примеры для изучения
//
//public class Warmup {
//    public static void main(String[] args) {
//        int age = 20;
//        boolean hasTicket = true;
//
//        if (age >= 18 && hasTicket) {
//            System.out.println("Вход разрешён");
//        }
//
//        int day = 6;
//
//        if (day == 6 || day == 7) {
//            System.out.println("Выходной");
//        }
//
//        boolean isRaining = false;
//
//        if (!isRaining) {
//            System.out.println("Можно гулять");
//        }
//
//        int week = 3;
//
//        switch (day) {
//            case 1:
//                System.out.println("Понедельник");
//                break;
//
//            case 2:
//                System.out.println("Вторник");
//                break;
//
//            case 3:
//                System.out.println("Среда");
//                break;
//
//            case 4:
//                System.out.println("Четверг");
//                break;
//
//            default:
//                System.out.println("Неизвестный день");
//        }
//
//        int number = 2;
//
//        String result = switch (number) {
//            case 1 -> {
//                System.out.println("Выбран первый вариант");
//            yield "One";
//            }
//            case 2 -> {
//                System.out.println("Выбран второй вариант");
//                yield "Two";
//            }
//            default -> "Другой вариант";
//        };
//        System.out.println(result);
//    }
//}


//это первое задание FizzBuzz
//public class Warmup {
//    public static void main(String[] args) {
//        for (int i = 1; i <= 30; i++) {
//
//            if (i % 3 == 0 && i % 5 == 0) {
//                System.out.println("FizzBuzz");
//            } else if (i % 3 == 0) {
//                System.out.println("Fizz");
//            } else if(i % 5 == 0) {
//                System.out.println("Buzz");
//            } else {
//                System.out.println(i);
//            }
//
//        }
//    }
//}

//задание второе Таблица умножения
//public class Warmup {
//    public static void main(String[] args) {
//
//        for (int i = 1; i <= 10; i++) {
//
//            for (int j = 1; j <= 10; j++) {
//
//                System.out.println(i + " x " + j + " = " + (i * j));
//
//            }
//
//            System.out.println();
//        }
//    }
//}

//задание 3 Вывод простых чисел
//public class Warmup {
//    public static void main(String[] args) {
//        for (int number = 2; number <= 100; number++) {
//
//            boolean isPrime = true;
//
//            for (int i = 2; i < number; i++) {
//
//                if (number % i == 0) {
//                    isPrime = false;
//                    break;
//                }
//            }
//
//            if (isPrime) {
//                System.out.println(number);
//            }
//        }
//    }
//}

// задание 4 Угадай число

import java.util.Random;
import java.util.Scanner;

public class Warmup {
    public static void main(String[] args) {

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int secretNumber = random.nextInt(100) + 1;
        int guess = 0;

        System.out.println("Угадайте число от 1 до 100!");

        while (guess != secretNumber) {

            System.out.print("Введите число: ");
            guess = scanner.nextInt();

            if (guess < secretNumber) {
                System.out.println("Загаданное число больше!");

            } else if (guess > secretNumber) {
                System.out.println("Загаданное число меньше!");

            } else {
                System.out.println("Поздравляем! Вы угадали!");
            }
        }

        scanner.close();
    }
}