package day04;

import java.util.Arrays;

//public class PracticeMassive {
//    public static void main(String[] args) {
//        int[] numbers = {5, 3, 8, 1, 9, 2};
//
//        int sum = 0;
//        int min = numbers[0];
//        int max = numbers[0];
//
//        for (int i = 0; i < numbers.length; i++) {
//            sum += numbers[i];
//            if (numbers[i] < min) min = numbers[i];
//            if (numbers[i] > max) max = numbers[i];
//        }
//
//        System.out.println(Arrays.toString(numbers));
//        System.out.println("Сумма: " + sum + ", min: " + min + ", max: " + max);
//    }

//    static void reverse(int[] arr) {
//        for (int i = 0; i < arr.length / 2; i++) {
//            int tmp = arr[i];
//            arr[i] = arr[arr.length - 1 - i];
//            arr[arr.length - 1 - i] = tmp;
//        }
//    }
//
//    public static void main(String[] args) {
//        int[] data = {1, 2, 3, 4, 5};
//        reverse(data);
//        System.out.println(Arrays.toString(data));
//    }
//}

//public class PracticeMassive {
//        static void bubbleSort(int[] arr) {
//        for (int pass = 0; pass < arr.length - 1; pass++) {
//            boolean swapped = false;
//
//            for (int j = 0; j < arr.length - 1 - pass; j++) {
//                if (arr[j] > arr[j + 1]) {
//                    int tmp = arr[j];
//                    arr[j] = arr[j + 1];
//                    arr[j + 1] = tmp;
//                    swapped = true;
//                }
//            }
//
//            if (!swapped) break;
//        }
//    }
//    public static void main(String[] args) {
//        int[] nums = {6, 2, 9, 1, 5};
//        bubbleSort(nums);
//        System.out.println(Arrays.toString(nums));
//    }
//}

public class PracticeMassive {
    public static void main(String[] args) {
//        int[] arr = {4, 2, 7, 2, 4, 9};
//
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = i + 1; j < arr.length; j++) {
//                if (arr[i] == arr[j]) {
//                    System.out.println("Дубликат: " + arr[i] +
//                            " (индексы " + i + " и " + j + ")");
//                }
//            }
//        }

        int[] arr = {4, 2, 7, 2, 4, 4, 9};

        for (int i = 0; i < arr.length; i++) {
            // 1. Пропускаем значение, если уже учитывали его раньше
            boolean seenBefore = false;
            for (int j = 0; j < i; j++) {
                if (arr[j] == arr[i]) {
                    seenBefore = true;
                    break;
                }
            }
            if (seenBefore) continue;

            // 2. Считаем, сколько раз значение встречается правее
            int count = 1;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] == arr[i]) count++;
            }

            if (count > 1) {
                System.out.println(arr[i] + " встречается " + count + " раз(а)");
            }
        }
    }
}
