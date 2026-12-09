import java.util.*;

/** Original standalone adapter; online acceptance unverified. */
class Solution {
    public boolean isAnagram(String s, String t) { return h_isAnagramCodePoints(s,t); }

    public static boolean h_isWellFormedUtf16(String text) {
        for (int i = 0; i < text.length(); i++) {
            char unit = text.charAt(i);
            if (Character.isHighSurrogate(unit)) {
                if (i + 1 == text.length() || !Character.isLowSurrogate(text.charAt(i + 1))) return false;
                i++;
            } else if (Character.isLowSurrogate(unit)) return false;
        }
        return true;
    }

    private static void h_requireWellFormed(String text) {
        if (!h_isWellFormedUtf16(text)) throw new IllegalArgumentException("unpaired UTF-16 surrogate");
    }

    public static Map<Integer,Integer> h_codePointFrequencies(String text) {
        h_requireWellFormed(text);
        Map<Integer,Integer> counts = new HashMap<>();
        text.codePoints().forEach(point -> counts.merge(point, 1, Integer::sum));
        return Map.copyOf(counts);
    }

    public static boolean h_isAnagramCodePoints(String first, String second) {
        return h_codePointFrequencies(first).equals(h_codePointFrequencies(second));
    }
}
