import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/** Independent direct comparisons and exhaustive interval oracles, not matching implementation state. */
public final class StringSearchChecks {
    private static int checks;
    private StringSearchChecks() { }
    private static void equal(Object actual, Object expected) {
        checks++; if (!actual.equals(expected)) throw new AssertionError(actual + " != " + expected);
    }
    private static List<Integer> directMatches(String text, String pattern) {
        List<Integer> result = new ArrayList<>();
        for (int start = 0; start <= text.length() - pattern.length(); start++)
            if (text.startsWith(pattern, start)) result.add(start);
        return result;
    }
    private static void checkSearch(String text, String pattern) {
        List<Integer> expected = directMatches(text, pattern);
        equal(StringAlgorithms.kmpSearch(text, pattern), expected);
        equal(StringSearch.zSearch(text, pattern), expected);
        equal(StringSearch.rabinKarp(text, pattern), expected);
        equal(StringSearch.rabinKarp(text, pattern, 2, 5), expected);
    }
    private static boolean palindrome(String text, int left, int right) {
        while (left < right) if (text.charAt(left++) != text.charAt(right--)) return false;
        return true;
    }
    private static void checkString(String text) {
        int[] pi = StringAlgorithms.prefixFunction(text), z = StringSearch.zFunction(text);
        PalindromeAlgorithms.Radii radii = PalindromeAlgorithms.manacher(text);
        String best = ""; long count = 0;
        for (int i = 0; i < text.length(); i++) {
            int border = 0;
            for (int length = 1; length <= i; length++)
                if (text.regionMatches(0, text, i - length + 1, length)) border = length;
            equal(pi[i], border);
            int prefix = 0;
            if (i > 0) while (i + prefix < text.length() && text.charAt(prefix) == text.charAt(i + prefix)) prefix++;
            equal(z[i], prefix);
            int odd = 0, even = 0;
            for (int radius = 1; radius <= i + 1 && radius <= text.length() - i; radius++)
                if (palindrome(text, i - radius + 1, i + radius - 1)) odd = radius;
            for (int radius = 1; radius <= i && radius <= text.length() - i; radius++)
                if (palindrome(text, i - radius, i + radius - 1)) even = radius;
            equal(radii.odd()[i], odd); equal(radii.even()[i], even);
            for (int end = i; end < text.length(); end++) if (palindrome(text, i, end)) {
                count++;
                if (end - i + 1 > best.length()) best = text.substring(i, end + 1);
            }
        }
        equal(StringAlgorithms.longestPalindrome(text), best);
        equal(PalindromeAlgorithms.longestPalindrome(text), best);
        equal(PalindromeAlgorithms.countPalindromes(text), count);
        StringSearch.PolynomialHash hash = new StringSearch.PolynomialHash(text);
        for (int left = 0; left <= text.length(); left++) for (int right = left; right <= text.length(); right++) {
            StringSearch.PolynomialHash standalone = new StringSearch.PolynomialHash(text.substring(left, right));
            equal(hash.hash(left, right), standalone.hash(0, right - left));
        }
    }
    private static List<String> binaryStrings(int maximum) {
        List<String> words = new ArrayList<>();
        for (int length = 0; length <= maximum; length++) for (int mask = 0; mask < 1 << length; mask++) {
            StringBuilder word = new StringBuilder();
            for (int bit = 0; bit < length; bit++) word.append((mask & 1 << bit) == 0 ? 'a' : 'b');
            words.add(word.toString());
        }
        return words;
    }
    public static void main(String[] args) {
        for (String text : binaryStrings(7)) {
            checkString(text);
            for (String pattern : binaryStrings(3)) checkSearch(text, pattern);
        }
        Random random = new Random(20261209);
        char[] alphabet = {'a', 'b', '#', '\0', '\uD83D', '\uDE00', '\uffff'};
        for (int trial = 0; trial < 600; trial++) {
            StringBuilder text = new StringBuilder(), pattern = new StringBuilder();
            for (int i = random.nextInt(20); i > 0; i--) text.append(alphabet[random.nextInt(alphabet.length)]);
            for (int i = random.nextInt(8); i > 0; i--) pattern.append(alphabet[random.nextInt(alphabet.length)]);
            checkString(text.toString()); checkSearch(text.toString(), pattern.toString());
        }
        equal(Arrays.toString(StringAlgorithms.prefixFunction("ababaca")), "[0, 0, 1, 2, 3, 0, 1]");
        equal(Arrays.toString(StringSearch.zFunction("aabcaab")), "[0, 1, 0, 0, 3, 1, 0]");
        StringSearch.PolynomialHash collision = new StringSearch.PolynomialHash("af", 2, 5);
        equal(collision.hash(0, 1), collision.hash(1, 2));
        equal(StringSearch.rabinKarp("fa", "a", 2, 5), List.of(1));
        StringSearch.PolynomialHash numeric = new StringSearch.PolynomialHash("abc", 10, 101);
        equal(numeric.hash(1, 3), 80L);
        equal(new StringSearch.PolynomialHash("aba", 10, 101).hash(0, 3), 81L);
        equal(new StringSearch.PolynomialHash("bab", 10, 101).hash(0, 3), 71L);
        equal(StringSearch.rabinKarp("ababa", "aba", 10, 101), List.of(0, 2));
        String repeated = "a".repeat(100000);
        equal(PalindromeAlgorithms.countPalindromes(repeated), 5000050000L);
        equal(PalindromeAlgorithms.longestPalindrome(repeated), repeated);
        try { new StringSearch.PolynomialHash("x", 1, 5); throw new AssertionError(); }
        catch (IllegalArgumentException expected) { checks++; }
        try { collision.hash(-1, 1); throw new AssertionError(); }
        catch (IndexOutOfBoundsException expected) { checks++; }
        System.out.println("String search / palindrome oracle checks passed: " + checks);
    }
}
