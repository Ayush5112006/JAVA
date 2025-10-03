import java.util.*;

public class p72 {
    public static HashMap<String, Integer> countWords(String paragraph) {
        HashMap<String, Integer> wordCount = new HashMap<>();
        String[] words = paragraph.toLowerCase().split("\\W+"); 
        for (String word : words) {
            if (!word.isEmpty()) {
                wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
            }
        }
        return wordCount;
    }
    public static LinkedHashMap<String, Integer> maintainInsertionOrder(HashMap<String, Integer> wordCount, String paragraph) {
        LinkedHashMap<String, Integer> orderedMap = new LinkedHashMap<>();
        String[] words = paragraph.toLowerCase().split("\\W+");

        for (String word : words) {
            if (!word.isEmpty() && !orderedMap.containsKey(word)) {
                orderedMap.put(word, wordCount.get(word));
            }
        }
        return orderedMap;
    }
    public static TreeMap<String, Integer> sortByKey(HashMap<String, Integer> wordCount) {
        return new TreeMap<>(wordCount);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a paragraph:");
        String paragraph = sc.nextLine();
        HashMap<String, Integer> wordCount = countWords(paragraph);
        LinkedHashMap<String, Integer> linkedWordCount = maintainInsertionOrder(wordCount, paragraph);
        TreeMap<String, Integer> sortedWordCount = sortByKey(wordCount);

        System.out.println("\nWord Frequency using HashMap (Unordered) ");
        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        System.out.println("\n Word Frequency using LinkedHashMap (Insertion Order) ");
        for (Map.Entry<String, Integer> entry : linkedWordCount.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        System.out.println("\n Word Frequency using TreeMap (Sorted by Key) ");
        for (Map.Entry<String, Integer> entry : sortedWordCount.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        System.out.println("\nProgram by: 24DCS139 Ayush Thummar");
    }
}
