import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Original exercise answers; compile with the other string example classes. */
public final class StringExercises {
    private StringExercises() { }
    public static boolean repeatedBlock(String text) {
        if (text.isEmpty()) return false;
        int[] pi = StringAlgorithms.prefixFunction(text);
        int border = pi[text.length() - 1], period = text.length() - border;
        return border > 0 && text.length() % period == 0;
    }
    public static List<Integer> properBorders(String text) {
        int[] z = StringSearch.zFunction(text); List<Integer> result = new ArrayList<>();
        for (int i = 1; i < text.length(); i++) if (z[i] == text.length() - i) result.add(z[i]);
        Collections.reverse(result); return List.copyOf(result);
    }
    /** Radii must be unmodified output of manacher for the string being queried. */
    public static boolean palindromeRange(PalindromeAlgorithms.Radii radii, int left, int right) {
        if (radii.odd().length != radii.even().length) throw new IllegalArgumentException("inconsistent radii");
        if (left < 0 || right < left || right > radii.odd().length) throw new IndexOutOfBoundsException();
        int length = right - left;
        if (length == 0) return true;
        int center = left + length / 2;
        return (length & 1) == 1 ? radii.odd()[center] >= length / 2 + 1 : radii.even()[center] >= length / 2;
    }
    /** Reuse a precomputed hash only if it belongs to text and the same unit content. */
    public static boolean equalRanges(String text, StringSearch.PolynomialHash hash,
                                     int firstLeft, int firstRight, int secondLeft, int secondRight) {
        // Validate both ranges even when lengths differ.
        java.util.Objects.checkFromToIndex(firstLeft, firstRight, text.length());
        java.util.Objects.checkFromToIndex(secondLeft, secondRight, text.length());
        int length = firstRight - firstLeft;
        return length == secondRight - secondLeft && hash.hash(firstLeft, firstRight) == hash.hash(secondLeft, secondRight)
            && text.regionMatches(firstLeft, text, secondLeft, length);
    }
    public static void main(String[] args) {
        System.out.println(repeatedBlock("abab") + "/" + repeatedBlock("ababa"));
        System.out.println(properBorders("ababa"));
        System.out.println(palindromeRange(PalindromeAlgorithms.manacher("abba"), 0, 4));
        StringSearch.PolynomialHash hash = new StringSearch.PolynomialHash("af", 2, 5);
        System.out.println(equalRanges("af", hash, 0, 1, 1, 2));
    }
}
