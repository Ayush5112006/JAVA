import java.util.*;

class ChatSanitizer {
    private static final String[] badWords = {"idiot","stupid","dumb"};
    private static final String[][] emojis = {
        {":smile:", "😊"},
        {":sad:", "😢"},
        {":heart:", "❤️"}
    };
    private static final String[] abbreviations = {"brb","idk","lol","omg"};

    public static String sanitize(String input) {
        String msg = input.replaceAll("[^a-zA-Z0-9\\s:]", "");
        msg = msg.trim().replaceAll("\\s+", " ");
        String[] words = msg.split(" ");
        StringBuilder sb = new StringBuilder();
        int abbrCount = 0;

        for (String w : words) {
            String lw = w.toLowerCase();
            if (contains(badWords, lw)) {
                sb.append("*** ");
            } else if (emojiReplace(w) != null) {
                sb.append(emojiReplace(w)).append(" ");
            } else {
                if (contains(abbreviations, lw)) abbrCount++;
                sb.append(w).append(" ");
            }
        }

        String result = sb.toString().trim();
        if (result.length() > 0) result = capitalizeSentences(result);
        if (abbrCount > 0) result += " (Abbreviations detected: " + abbrCount + ")";
        return result;
    }

    private static boolean contains(String[] arr, String word) {
        for (String s : arr) {
            if (s.equalsIgnoreCase(word)) return true;
        }
        return false;
    }

    private static String emojiReplace(String word) {
        for (String[] pair : emojis) {
            if (pair[0].equals(word)) return pair[1];
        }
        return null;
    }

    private static String capitalizeSentences(String text) {
        String[] sentences = text.split("(?<=[.!?]) ");
        StringBuilder sb = new StringBuilder();
        for (String s : sentences) {
            if (s.length() > 0) sb.append(s.substring(0,1).toUpperCase()).append(s.substring(1).toLowerCase()).append(" ");
        }
        return sb.toString().trim();
    }
}

public class p21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter message:");
        String input = sc.nextLine();
        String output = ChatSanitizer.sanitize(input);
        System.out.println("Sanitized: " + output);
        System.out.println("24DCS139 Ayush Thummar");
    }
}
