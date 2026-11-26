package day04;

import java.util.Arrays;

public class Massive {
    public static void main(String[] args) {
//        int[] numbers = {10, 20, 30, 40, 50}; //вариант первый

//        int[] students = new int[5]; //вариант второй
//        numbers[0] = 10;
//        numbers[1] = 20;
//        numbers[2] = 30;
//        numbers[3] = 40;
//        numbers[4] = 50;
//        System.out.println(numbers[0]); // result 0

//        int [] number = {10, 20, 30, 40, 50};
//        for (int i = 0; i < number.length; i++) {
//            System.out.println(number [i]);
//        }

        //Цикл for-each
//        int [] numbers = {10, 20, 30, 40, 50};
//        for (int number : numbers) { //«Для каждого элемента number внутри массива numbers выполни следующие действия».
//            System.out.println(number);
//        }

        //Поиск минимума и максимума
        //Поиск максимума
//        int[] grades = {90, 20, 50, 100, 21};
//
//        int max = grades[0];
//
//        for(int i = 1; i < grades.length; i++) {
//            if (grades[i] > max) {
//                max = grades[i];
//            }
//        }
//        System.out.println("Maximum: " + max);

//        Minimum
//        int[] grades = {50, 97, 18, 25, 40};
//
//        int min = grades[0];
//
//        for(int i = 1; i < grades.length; i++) {
//            if (grades[i] < min) {
//                min = grades[i];
//            }
//        }
//        System.out.println("Minimum: " + min);

        //Arrays
//        int[] numbers = {10, 40, 60, 20, 30, 50};
//        System.out.println(Arrays.toString(numbers));

        //Arrays.sort()
//        int[] numbers = {50, 20, 10, 30, 40};
//
//        Arrays.sort(numbers);
//        System.out.println(Arrays.toString(numbers));

        //Arrays.fill()
//        int[] numbers = new int[5];
//        Arrays.fill(numbers, 7);
//        System.out.println(Arrays.toString(numbers));

        //Можно заполнить не весь массив, а только определённый диапазон:
//        int[] numbers = {1, 2, 3, 4, 5};
//        Arrays.fill(numbers, 1, 3, 5);
//        System.out.println(Arrays.toString(numbers));

        //Arrays.copyOf()
//        int[] numbers = {10, 20, 30};
//        int[] copy = Arrays.copyOf(numbers, numbers.length);
//        System.out.println(Arrays.toString(copy));

        //Но зачем копировать массив?
        //Представь, что у тебя есть оригинальный массив, который нельзя изменять. Ты хочешь работать с его копией.

//        int[] numbers = {1, 2, 3, 4};
//        int[] copy = Arrays.copyOf(numbers, numbers.length);
//        copy[2] = 999;
//        System.out.println(Arrays.toString(numbers));
//        System.out.println(Arrays.toString(copy));

        //Ещё одна интересная возможность — увеличить размер копии:
//        int[] numbers = {1, 2, 3, 4};
//        int[] copy = Arrays.copyOf(numbers, 5);
//        System.out.println(Arrays.toString(copy));

        //Двумерные массивы
        //Как создать двумерный массив?

//        int[][] numbers = {
//                {1, 2, 3},
//                {4, 5, 6},
//                {7, 8, 9}
//        };
        //Получить конкретное значение можно через два индекса:
//        System.out.println(numbers[0][0]);
//        System.out.println(numbers[1][2]);
//        System.out.println(numbers[2][1]);
        //Первое число — номер строки, второе — номер столбца.

        //Как создать двумерный массив заданного размера?
//       int[][] numbers = new int[3][4];
        //Это означает:
        //- 3 строки.
        //- 4 столбца.
        //- Всего 12 элементов.

        //Как перебирать двумерный массив?
//        int[][] numbers = {
//                {1, 2, 3},
//                {4, 5, 6},
//                {7, 8, 9}
//        };
//        for (int i = 0; i < numbers.length; i++) {
//            for (int j = 0; j < numbers[i].length; j++) {
//                System.out.println(numbers[i][j] + "");
//            }
//        System.out.println();
//        }

        //Перебор двумерного массива через for-each
        int[][] numbers = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        for(int[] row : numbers) {
            for(int number : row) {
                System.out.println(number + "");
            }
            System.out.println();
        }
    }
}
