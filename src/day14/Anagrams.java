package day14;

import java.util.*;

public class Anagrams {
    public static List<List<String>> groupAnagrams(String[] words) {
        Map<String, List<String>> groups = new HashMap<>();
        for (String word : words) {
            String key = sortLetters(word);
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }

    private static String sortLetters(String word) {
        char[] chars = word.toLowerCase().toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }

    public static void main(String[] args) {
        String[] english = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println(groupAnagrams(english));

        String[] russian = {"Пила", "кот", "липа", "апельсин", "ток", "спаниель", "дом",};
        System.out.println(groupAnagrams(russian));
    }
}
