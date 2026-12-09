import java.util.Arrays;

/** Sliding windows over UTF-16 units; ties choose the leftmost interval. */
public final class StringWindows {
    private StringWindows() { }
    public static String longestUniqueSubstring(String text) {
        int[] last = new int[Character.MAX_VALUE + 1]; Arrays.fill(last, -1);
        int left = 0, bestStart = 0, bestLength = 0;
        for (int right = 0; right < text.length(); right++) {
            char unit = text.charAt(right); left = Math.max(left, last[unit] + 1); last[unit] = right;
            if (right - left + 1 > bestLength) { bestStart = left; bestLength = right - left + 1; }
        }
        return text.substring(bestStart, bestStart + bestLength);
    }
    public static String minimumWindow(String source, String target) {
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
    public static void main(String[] args) {
        System.out.println(longestUniqueSubstring("abba"));
        System.out.println(minimumWindow("ADOBECODEBANC", "ABC"));
    }
}
