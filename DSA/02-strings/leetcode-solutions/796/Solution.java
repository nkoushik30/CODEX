import java.util.*;

/** Original standalone adapter; online acceptance unverified. */
class Solution {
    public boolean rotateString(String s, String goal) { return h_isRotation(s,goal); }

    public static int[] h_prefixFunction(String pattern) {
        int[] pi = new int[pattern.length()];
        for (int i = 1, j = 0; i < pattern.length(); i++) {
            while (j > 0 && pattern.charAt(i) != pattern.charAt(j)) j = pi[j - 1];
            if (pattern.charAt(i) == pattern.charAt(j)) j++;
            pi[i] = j;
        }
        return pi;
    }

    public static List<Integer> h_kmpSearch(String text, String pattern) {
        List<Integer> matches = new ArrayList<>();
        if (pattern.isEmpty()) {
            for (int i = 0; i <= text.length(); i++) matches.add(i);
            return matches;
        }
        int[] pi = h_prefixFunction(pattern);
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

    public static boolean h_isRotation(String first, String second) {
        return first.length() == second.length()
            && !h_kmpSearch(first + first, second).isEmpty();
    }
}
