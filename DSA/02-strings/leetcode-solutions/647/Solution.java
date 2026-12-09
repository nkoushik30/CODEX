import java.util.*;

/** Original standalone adapter; online acceptance unverified. */
class Solution {
    public int countSubstrings(String s) { return Math.toIntExact(h_countPalindromes(s)); }

    public record Radii(int[] odd, int[] even) { }
    public static Radii h_manacher(String text) {
        int length = text.length(); int[] odd = new int[length], even = new int[length];
        for (int i = 0, left = 0, right = -1; i < length; i++) {
            int radius = i > right ? 1 : Math.min(odd[left + (right - i)], right - i + 1);
            while (radius <= i && radius < length - i
                    && text.charAt(i - radius) == text.charAt(i + radius)) radius++;
            odd[i] = radius;
            if (i + radius - 1 > right) { left = i - radius + 1; right = i + radius - 1; }
        }
        for (int i = 0, left = 0, right = -1; i < length; i++) {
            int radius = i > right ? 0 : Math.min(even[left + (right - i + 1)], right - i + 1);
            while (radius < i && radius < length - i
                    && text.charAt(i - radius - 1) == text.charAt(i + radius)) radius++;
            even[i] = radius;
            if (i + radius - 1 > right) { left = i - radius; right = i + radius - 1; }
        }
        return new Radii(odd, even);
    }

    public static long h_countPalindromes(String text) {
        Radii radii = h_manacher(text); long count = 0;
        for (int radius : radii.odd()) count += radius;
        for (int radius : radii.even()) count += radius;
        return count;
    }
}
