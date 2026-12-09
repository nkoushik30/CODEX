import java.util.*;

/** Original standalone adapter; online acceptance unverified. */
class Solution {
    public String minWindow(String s, String t) { return h_minimumWindow(s,t); }

    public static String h_minimumWindow(String source, String target) {
        if (target.isEmpty()) return "";
        int[] need = new int[Character.MAX_VALUE + 1];
        for (int i = 0; i < target.length(); i++) need[target.charAt(i)]++;
        int remaining = target.length(), left = 0, bestStart = -1, bestLength = Integer.MAX_VALUE;
        for (int right = 0; right < source.length(); right++) {
            char unit = source.charAt(right);
            if (need[unit] > 0) remaining--;
            need[unit]--;
            while (remaining == 0) {
                if (right - left + 1 < bestLength) { bestStart = left; bestLength = right - left + 1; }
                char outgoing = source.charAt(left++);
                if (++need[outgoing] > 0) remaining++;
            }
        }
        return bestStart < 0 ? "" : source.substring(bestStart, bestStart + bestLength);
    }
}
