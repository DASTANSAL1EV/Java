package day05;

//public class Practice05 {
//    public static boolean isPalindrome(String text) {
//        String clean = text.replaceAll("\\s+", "").toLowerCase();
//        String reserved = new StringBuilder(clean).reverse().toString();
//        return clean.equals(reserved);
//    }
//    public static void main(String[] args) {
//        System.out.println(isPalindrome("level"));
//        System.out.println(isPalindrome("Java"));
//        System.out.println(isPalindrome("Never odd or even"));
//    }
//
//}

//public class Practice05 {
//    public static int countVowels(String text) {
//        String vowels = "aeiou";
//        int count = 0;
//        String lowerText = text.toLowerCase();
//
//        for (int i = 0; i < lowerText.length(); i++) {
//            char ch = lowerText.charAt(i);
//
//            if (vowels.indexOf(ch) != -1) {
//                count++;
//            }
//        }
//        return count;
//    }
//    public static void main(String[] args) {
//        System.out.println(countVowels("Programming"));
//        System.out.println(countVowels("Java"));
//        System.out.println(countVowels("AEIOU"));
//    }
//}

//public class Practice05 {
//    public static String reverseWords(String sentence) {
//        String[] words = sentence.trim().split("\\s+");
//        StringBuilder result = new StringBuilder();
//
//        for (int i = words.length - 1; i >= 0; i--) {
//            result.append(words[i]);
//            if (i > 0) {
//                result.append(" ");
//            }
//        }
//        return result.toString();
//    }
//    public static void main(String[] args) {
//        System.out.println("Разворот: " + reverseWords("Я изучаю язык Java"));
//    }
//}

//public class Practice05 {
//    public static long factorial(int n) {
//        if (n <= 1) {
//            return 1;
//        }
//        return n * factorial(n - 1);
//    }
//    public static void main(String[] args) {
//        System.out.println("Факториал 5: " + factorial(5));
//    }
//}

public class Practice05 {
    public static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
    public static void main(String[] args) {
        System.out.println("6-е число Фибоначчи: " + fibonacci(6));
    }
}