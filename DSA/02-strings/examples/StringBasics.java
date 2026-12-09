import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/** Distinct UTF-16-unit and well-formed-code-point contracts; no implicit normalization. */
public final class StringBasics {
    private StringBasics() { }
    public static boolean isWellFormedUtf16(String text) {
        for (int i = 0; i < text.length(); i++) {
            char unit = text.charAt(i);
            if (Character.isHighSurrogate(unit)) {
                if (i + 1 == text.length() || !Character.isLowSurrogate(text.charAt(i + 1))) return false;
                i++;
            } else if (Character.isLowSurrogate(unit)) return false;
        }
        return true;
    }
    private static void requireWellFormed(String text) {
        if (!isWellFormedUtf16(text)) throw new IllegalArgumentException("unpaired UTF-16 surrogate");
    }
    public static int[] unitFrequencies(String text) {
        int[] counts = new int[Character.MAX_VALUE + 1];
        for (int i = 0; i < text.length(); i++) counts[text.charAt(i)]++;
        return counts;
    }
    public static Map<Integer,Integer> codePointFrequencies(String text) {
        requireWellFormed(text);
        Map<Integer,Integer> counts = new HashMap<>();
        text.codePoints().forEach(point -> counts.merge(point, 1, Integer::sum));
        return Map.copyOf(counts);
    }
    public static boolean isAnagramCodePoints(String first, String second) {
        return codePointFrequencies(first).equals(codePointFrequencies(second));
    }
    public static boolean isAnagramBySorting(String first, String second) {
        requireWellFormed(first); requireWellFormed(second);
        int[] a = first.codePoints().toArray(), b = second.codePoints().toArray();
        Arrays.sort(a); Arrays.sort(b); return Arrays.equals(a, b);
    }
    public static boolean palindromeUnits(String text) {
        for (int left = 0, right = text.length() - 1; left < right; left++, right--)
            if (text.charAt(left) != text.charAt(right)) return false;
        return true;
    }
    public static boolean palindromeCodePoints(String text) {
        requireWellFormed(text); int[] points = text.codePoints().toArray();
        for (int left = 0, right = points.length - 1; left < right; left++, right--)
            if (points[left] != points[right]) return false;
        return true;
    }
    public static int compareCodePoints(String first, String second) {
        requireWellFormed(first); requireWellFormed(second); int a = 0, b = 0;
        while (a < first.length() && b < second.length()) {
            int x = first.codePointAt(a), y = second.codePointAt(b);
            if (x != y) return Integer.compare(x, y);
            a += Character.charCount(x); b += Character.charCount(y);
        }
        return Integer.compare(first.length() - a, second.length() - b);
    }
    public static String reverseCodePoints(String text) {
        requireWellFormed(text); int[] points = text.codePoints().toArray();
        StringBuilder result = new StringBuilder(text.length());
        for (int i = points.length - 1; i >= 0; i--) result.appendCodePoint(points[i]);
        return result.toString();
    }
    public static void main(String[] args) {
        String original = "cat", changed = original.replace('c', 'b');
        StringBuilder builder = new StringBuilder("ab"); String snapshot = builder.toString(); builder.append('c');
        StringBuffer buffer = new StringBuffer(); buffer.append("local").append('!');
        System.out.println(original + "/" + changed + "; snapshot=" + snapshot + "; builder=" + builder + "; buffer=" + buffer);
        String face = "\uD83D\uDE00";
        System.out.println("units=" + face.length() + ", points=" + face.codePointCount(0, face.length()));
        System.out.println(palindromeUnits(face) + "/" + palindromeCodePoints(face));
    }
}
