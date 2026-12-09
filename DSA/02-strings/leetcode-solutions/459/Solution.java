import java.util.*;

/** Original standalone adapter; online acceptance unverified. */
class Solution {
    public boolean repeatedSubstringPattern(String s) { return h_repeatedBlock(s); }

    public static int[] h_prefixFunction(String pattern) {
        int[] pi = new int[pattern.length()];
        for (int i = 1, j = 0; i < pattern.length(); i++) {
            while (j > 0 && pattern.charAt(i) != pattern.charAt(j)) j = pi[j - 1];
            if (pattern.charAt(i) == pattern.charAt(j)) j++;
            pi[i] = j;
        }
        return pi;
    }

    public static boolean h_repeatedBlock(String text) {
        if (text.isEmpty()) return false;
        int[] pi = h_prefixFunction(text);
        int border = pi[text.length() - 1], period = text.length() - border;
        return border > 0 && text.length() % period == 0;
    }
}
