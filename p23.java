import java.util.*;
import java.util.regex.*;

class PatternMatcher {
    public static List<Integer> findSubstringMatches(String text, String pattern) {
        List<Integer> matches = new ArrayList<>();
        for (int i = 0; i <= text.length() - pattern.length(); i++) {
            if (text.startsWith(pattern, i)) {
                matches.add(i);
            }
        }
        return matches;
    }

    public static List<Integer> findOverlappingMatches(String text, String pattern) {
        List<Integer> matches = new ArrayList<>();
        int index = 0;
        while ((index = text.indexOf(pattern, index)) != -1) {
            matches.add(index);
            index++; 
        }
        return matches;
    }

    public static List<Integer> findRegexMatches(String text, String regex) {
        List<Integer> matches = new ArrayList<>();
        Matcher m = Pattern.compile(regex).matcher(text);
        while (m.find()) {
            matches.add(m.start());
        }
        return matches;
    }

    public static String replacePattern(String text, String pattern) {
        return text.replaceAll(Pattern.quote(pattern), "**");
    }
}

public class p23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter text:");
        String text = sc.nextLine();
        System.out.println("Enter pattern:");
        String pattern = sc.nextLine();

        List<Integer> brute = PatternMatcher.findSubstringMatches(text, pattern);
        List<Integer> overlap = PatternMatcher.findOverlappingMatches(text, pattern);
        List<Integer> regex = PatternMatcher.findRegexMatches(text, pattern);
        String replaced = PatternMatcher.replacePattern(text, pattern);

        System.out.println("Non-overlapping matches at: " + brute);
        System.out.println("Overlapping matches at: " + overlap);
        System.out.println("Regex matches at: " + regex);
        System.out.println("Replaced text: " + replaced);

        System.out.println("24DCS139 Ayush Thummar");
    }
}
