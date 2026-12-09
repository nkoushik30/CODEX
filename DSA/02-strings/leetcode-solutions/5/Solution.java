import java.util.*;

/** Original standalone adapter; online acceptance unverified. */
class Solution {
    public String longestPalindrome(String s) { return h_longestPalindrome(s); }

    public static String h_longestPalindrome(String s) {
        int bestStart = 0, bestLength = 0;
        for (int center = 0; center < s.length(); center++) {
            int odd = h_expand(s, center, center);
            int even = h_expand(s, center, center + 1);
            int length = Math.max(odd, even);
            int start = center - (length - 1) / 2;
            if (length > bestLength) { bestStart = start; bestLength = length; }
        }
        return s.substring(bestStart, bestStart + bestLength);
    }

    private static int h_expand(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--; right++;
        }
        return right - left - 1;
    }
}
