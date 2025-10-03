import java.util.*;

class PalindromeUtility {
    public static boolean isPalindrome(String text) {
        String clean = text.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        String rev = new StringBuilder(clean).reverse().toString();
        return clean.length() > 1 && clean.equals(rev);
    }

    public static void analyzeParagraph(String paragraph) {
        Set<String> uniquePalindromes = new HashSet<>();
        Map<String,Integer> freq = new HashMap<>();

        String[] words = paragraph.split("\\s+");
        System.out.println("Palindrome Words:");
        for (String w : words) {
            if (isPalindrome(w)) {
                System.out.println(w);
                uniquePalindromes.add(w.toLowerCase());
                freq.put(w.toLowerCase(), freq.getOrDefault(w.toLowerCase(), 0) + 1);
            }
        }

        String[] sentences = paragraph.split("[.!?]");
        System.out.println("\nPalindrome Sentences:");
        for (String s : sentences) {
            if (isPalindrome(s)) {
                System.out.println(s.trim());
                uniquePalindromes.add(s.toLowerCase().trim());
                freq.put(s.toLowerCase().trim(), freq.getOrDefault(s.toLowerCase().trim(), 0) + 1);
            }
        }

        System.out.println("\nUnique Palindromes and Frequency:");
        for (String p : freq.keySet()) {
            System.out.println(p + " → " + freq.get(p));
        }
    }
}

public class p22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter paragraph:");
        String para = sc.nextLine();
        PalindromeUtility.analyzeParagraph(para);
        System.out.println("24DCS139 Ayush Thummar");
    }
}
