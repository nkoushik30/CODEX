import java.util.ArrayList;
import java.util.List;

/** Java 17 examples for string search and palindrome patterns. */
public final class StringAlgorithms {
    private StringAlgorithms() { }

    public static int[] prefixFunction(String pattern) {
        int[] pi = new int[pattern.length()];
        for (int i = 1, j = 0; i < pattern.length(); i++) {
            while (j > 0 && pattern.charAt(i) != pattern.charAt(j)) j = pi[j - 1];
            if (pattern.charAt(i) == pattern.charAt(j)) j++;
            pi[i] = j;
        }
        return pi;
    }

    /** Returns all UTF-16 code-unit start offsets; empty pattern matches each boundary. */
    public static List<Integer> kmpSearch(String text, String pattern) {
        List<Integer> matches = new ArrayList<>();
        if (pattern.isEmpty()) {
            for (int i = 0; i <= text.length(); i++) matches.add(i);
            return matches;
        }
        int[] pi = prefixFunction(pattern);
        for (int i = 0, j = 0; i < text.length(); i++) {
            while (j > 0 && text.charAt(i) != pattern.charAt(j)) j = pi[j - 1];
            if (text.charAt(i) == pattern.charAt(j)) j++;
            if (j == pattern.length()) {
                matches.add(i - j + 1);
                j = pi[j - 1];
            }
        }
        return matches;
    }

    /** Longest palindromic substring; ties return the leftmost occurrence. */
    public static String longestPalindrome(String s) {
        int bestStart = 0, bestLength = 0;
        for (int center = 0; center < s.length(); center++) {
            int odd = expand(s, center, center);
            int even = expand(s, center, center + 1);
            int length = Math.max(odd, even);
            int start = center - (length - 1) / 2;
            if (length > bestLength) { bestStart = start; bestLength = length; }
        }
        return s.substring(bestStart, bestStart + bestLength);
    }

    private static int expand(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--; right++;
        }
        return right - left - 1;
    }

    /** Code-point count differs from UTF-16 char count for supplementary characters. */
    public static int unicodeCodePointCount(String s) {
        return s.codePointCount(0, s.length());
    }

    public static void main(String[] args) {
        if (!kmpSearch("ababa", "aba").equals(List.of(0, 2))) throw new AssertionError();
        if (!kmpSearch("abc", "").equals(List.of(0, 1, 2, 3))) throw new AssertionError();
        if (!longestPalindrome("babad").equals("bab")) throw new AssertionError();
        if (!longestPalindrome("").isEmpty()) throw new AssertionError();
        if (unicodeCodePointCount("A\uD83D\uDE00") != 2) throw new AssertionError();
        System.out.println("StringAlgorithms checks passed");
    }
}
