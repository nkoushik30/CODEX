import java.util.*;

/** Original standalone adapter; online acceptance unverified. */
class Solution {
    public int lengthOfLongestSubstring(String s) { return h_longestUniqueSubstring(s).length(); }

    public static String h_longestUniqueSubstring(String text) {
        int[] last = new int[Character.MAX_VALUE + 1]; Arrays.fill(last, -1);
        int left = 0, bestStart = 0, bestLength = 0;
        for (int right = 0; right < text.length(); right++) {
            char unit = text.charAt(right); left = Math.max(left, last[unit] + 1); last[unit] = right;
            if (right - left + 1 > bestLength) { bestStart = left; bestLength = right - left + 1; }
        }
        return text.substring(bestStart, bestStart + bestLength);
    }
}
