import java.util.ArrayList;
import java.util.List;

/** Exact UTF-16-unit matching; hashes are filters, never equality proofs. */
public final class StringSearch {
    private StringSearch() { }
    public static final long DEFAULT_BASE = 911382323L;
    public static final long DEFAULT_MODULUS = 1000000007L;
    public static int[] zFunction(String text) {
        int[] symbols = new int[text.length()];
        for (int i = 0; i < symbols.length; i++) symbols[i] = text.charAt(i);
        return zFunction(symbols);
    }
    private static int[] zFunction(int[] symbols) {
        int[] z = new int[symbols.length]; int left = 0, right = 0;
        for (int i = 1; i < symbols.length; i++) {
            if (i < right) z[i] = Math.min(right - i, z[i - left]);
            while (i + z[i] < symbols.length && symbols[z[i]] == symbols[i + z[i]]) z[i]++;
            if (i + z[i] > right) { left = i; right = i + z[i]; }
        }
        return z;
    }
    public static List<Integer> zSearch(String text, String pattern) {
        List<Integer> matches = new ArrayList<>();
        if (pattern.isEmpty()) {
            for (int i = 0; i <= text.length(); i++) matches.add(i);
            return matches;
        }
        int[] joined = new int[Math.addExact(Math.addExact(pattern.length(), text.length()), 1)];
        for (int i = 0; i < pattern.length(); i++) joined[i] = pattern.charAt(i);
        joined[pattern.length()] = -1; // Outside every char value, including NUL and '#'.
        for (int i = 0; i < text.length(); i++) joined[pattern.length() + 1 + i] = text.charAt(i);
        int[] z = zFunction(joined);
        for (int i = pattern.length() + 1; i < joined.length; i++)
            if (z[i] >= pattern.length()) matches.add(i - pattern.length() - 1);
        return matches;
    }
    private static void validateParameters(long base, long modulus) {
        if (base < 2 || base >= modulus || modulus > DEFAULT_MODULUS)
            throw new IllegalArgumentException("require 2 <= base < modulus <= 1000000007");
    }
    /** High-to-low Horner convention, range [left,right); equal hashes can collide. */
    public static final class PolynomialHash {
        private final long[] prefix, powers;
        private final long modulus;
        public PolynomialHash(String text) { this(text, DEFAULT_BASE, DEFAULT_MODULUS); }
        public PolynomialHash(String text, long base, long modulus) {
            validateParameters(base, modulus); this.modulus = modulus;
            prefix = new long[Math.addExact(text.length(), 1)]; powers = new long[prefix.length]; powers[0] = 1;
            for (int i = 0; i < text.length(); i++) {
                prefix[i + 1] = (prefix[i] * base + text.charAt(i) + 1) % modulus;
                powers[i + 1] = powers[i] * base % modulus;
            }
        }
        public long hash(int left, int right) {
            if (left < 0 || right < left || right >= prefix.length) throw new IndexOutOfBoundsException();
            return (prefix[right] - prefix[left] * powers[right - left] % modulus + modulus) % modulus;
        }
    }
    public static List<Integer> rabinKarp(String text, String pattern) {
        return rabinKarp(text, pattern, DEFAULT_BASE, DEFAULT_MODULUS);
    }
    /** Exact verification makes worst-case time O(n*m); rolling hash uses O(1) working space. */
    public static List<Integer> rabinKarp(String text, String pattern, long base, long modulus) {
        validateParameters(base, modulus); List<Integer> matches = new ArrayList<>();
        int length = pattern.length();
        if (length == 0) {
            for (int i = 0; i <= text.length(); i++) matches.add(i);
            return matches;
        }
        if (length > text.length()) return matches;
        long wanted = 0, window = 0, highPower = 1;
        for (int i = 0; i < length; i++) {
            wanted = (wanted * base + pattern.charAt(i) + 1) % modulus;
            window = (window * base + text.charAt(i) + 1) % modulus;
            if (i + 1 < length) highPower = highPower * base % modulus;
        }
        for (int start = 0; start <= text.length() - length; start++) {
            if (window == wanted && text.regionMatches(start, pattern, 0, length)) matches.add(start);
            if (start < text.length() - length) {
                long outgoing = (text.charAt(start) + 1L) * highPower % modulus;
                window = (window - outgoing + modulus) % modulus;
                window = (window * base + text.charAt(start + length) + 1) % modulus;
            }
        }
        return matches;
    }
    public static void main(String[] args) {
        System.out.println(java.util.Arrays.toString(zFunction("aabcaab")));
        System.out.println(zSearch("ababa", "aba"));
        System.out.println(rabinKarp("ababa", "aba"));
        PolynomialHash tiny = new PolynomialHash("af", 2, 5);
        System.out.println("collision=" + (tiny.hash(0, 1) == tiny.hash(1, 2))
            + "; exact matches=" + rabinKarp("fa", "a", 2, 5));
    }
}
