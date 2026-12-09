package day13;

import java.util.*;

public class Main {
    static Set<String> uniqueWords(String text) {
        Set<String> result = new LinkedHashSet<>();
        for (String word : text.toLowerCase().split("[^\\\\p{L}]+")) {
            if (!word.isEmpty()) {
                result.add(word);
            }
        }
        return result;
    }

    static <T> Set<T> uniqueWords(Set<T> a, Set<T> b) {
        Set<T> result = new HashSet<>(a);
        return result;
    }

    static <T> Set<T> union(Set<T> a, Set<T> b) {
        Set<T> result = new HashSet<>(a);
        result.addAll(b);
        return result;
    }

    static <T> Set<T> intersection(Set<T> a, Set<T> b) {
        Set<T> result = new HashSet<>(a);
        result.retainAll(b);
        return result;
    }

    static <T> Set<T> difference(Set<T> a, Set<T> b) {
        Set<T> result = new HashSet<>(a);
        result.removeAll(b);
        return result;
    }

    static Character firstRepeating(String s) {
        Set<Character> seen = new HashSet<>();
        for (char c : s.toCharArray()) {
            if (!seen.add(c)) {
                return c;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        System.out.println(uniqueWords("Java is Fun, Java is the best. I love Java"));

        Set<Integer> a = Set.of(1, 2, 3, 4);
        Set<Integer> b = Set.of(3, 4, 5, 6);
        System.out.println("union = " + new TreeSet<>(union(a, b)));
        System.out.println("intersection = " + new TreeSet<>(intersection(a, b)));
        System.out.println("difference = " + new TreeSet<>(difference(a, b)));

        Set<BadBook> bad = new HashSet<>();
        bad.add(new BadBook("Effective Java", "Bloch"));
        bad.add(new BadBook("Effective Java", "Bloch"));
        System.out.println("Без equals/hashCode: " + bad.size());   // 2 (дубликат!)
        System.out.println(bad.contains(new BadBook("Effective Java", "Bloch")));

        Set<Book> good = new HashSet<>();
        good.add(new Book("Effective Java", "Bloch"));
        good.add(new Book("Effective Java", "Bloch"));
        System.out.println("С equals/hashCode: " + good.size());    // 1
        System.out.println(good.contains(new Book("Effective Java", "Bloch")));

        TreeSet<Integer> nums = new TreeSet<>(List.of(9, 3, 7, 3, 1, 5, 8, 1));
        System.out.println(nums);
        System.out.println(nums.first());
        System.out.println(nums.last());
        System.out.println(nums.headSet(5));

        System.out.println(firstRepeating("swiss"));
        System.out.println(firstRepeating("abcabc"));
        System.out.println(firstRepeating("abc"));

        Map<Person, Integer> map = new HashMap<>();
        map.put(new Person(19, "Dastan"), 1);
    }
}
