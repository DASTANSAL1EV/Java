package day14;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

public class WordFrequency {
    public static Map<String, Integer> countWords(String text) {
        Map<String, Integer> frequency = new HashMap<>();
        if (text == null || text.isBlank()) {
            return frequency;
        }
        String[] words = text.toLowerCase().split("[^\\\\p{L}\\\\p{N}]+");
        for (String word : words) {
            if (word.isEmpty()) {
                continue;
            }

            frequency.merge(word, 1, Integer::sum);
        }
        return frequency;
    }

    public static void main(String[] args) {
        String text = "Мама мыла раму. Рама была чистой, а мама - довольной! Мама, мама...";

        Map<String, Integer> frequency = countWords(text);

        System.out.println("HashMap (порядок НЕ гарантирует)");
        for (Map.Entry<String, Integer> entry : frequency.entrySet()) {
            System.out.println(" " + entry.getKey() + "=" + entry.getValue());
        }

        System.out.println("TreeMap (ключи по алфавиту):");
        Map<String, Integer> sorted = new TreeMap<>(frequency);
            for (Map.Entry<String, Integer> entry : sorted.entrySet()) {
                System.out.println(" " + entry.getKey() + "=" + entry.getValue());
            }
            String topWord = null;
            int topCount = 0;
            for (Map.Entry<String, Integer> entry : frequency.entrySet()) {
                if (entry.getValue() > topCount) {
                    topWord = entry.getKey();
                    topCount = entry.getValue();
                }
            }

        System.out.println("Чаще всего: " + topWord + "(" + topCount +")");
    }
}
