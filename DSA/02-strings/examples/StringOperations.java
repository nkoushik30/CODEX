import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

/** Unit-based string operations with explicit parsing and framing contracts. */
public final class StringOperations {
    private StringOperations() { }
    public static boolean isSubsequence(String candidate, String text) {
        int next = 0;
        for (int i = 0; i < text.length() && next < candidate.length(); i++)
            if (candidate.charAt(next) == text.charAt(i)) next++;
        return next == candidate.length();
    }
    public static String longestCommonPrefix(List<String> words) {
        for (String word : words) java.util.Objects.requireNonNull(word);
        if (words.isEmpty()) return "";
        String first = words.get(0);
        for (int i = 0; i < first.length(); i++)
            for (String word : words)
                if (i >= word.length() || first.charAt(i) != word.charAt(i))
                    return first.substring(0, i);
        return first;
    }
    public static boolean isRotation(String first, String second) {
        return first.length() == second.length()
            && !StringAlgorithms.kmpSearch(first + first, second).isEmpty();
    }
    /** Run-length output occupies a meaningful prefix; this is not an unambiguous general codec. */
    public static int compressRuns(char[] units) {
        int read = 0, write = 0;
        while (read < units.length) {
            int end = read + 1;
            while (end < units.length && units[end] == units[read]) end++;
            units[write++] = units[read]; int count = end - read;
            if (count > 1) {
                String digits = Integer.toString(count);
                for (int i = 0; i < digits.length(); i++) units[write++] = digits.charAt(i);
            }
            read = end;
        }
        return write;
    }
    /** UTF-16-unit lengths, '#' delimiter, no escaping needed within framed bodies. */
    public static String encodeStrings(List<String> words) {
        StringBuilder encoded = new StringBuilder();
        for (String word : words) encoded.append(word.length()).append('#').append(word);
        return encoded.toString();
    }
    public static List<String> decodeStrings(String encoded) {
        List<String> words = new ArrayList<>(); int index = 0;
        while (index < encoded.length()) {
            int length = 0, digits = 0;
            while (index < encoded.length() && encoded.charAt(index) != '#') {
                char unit = encoded.charAt(index++);
                if (unit < '0' || unit > '9') throw new IllegalArgumentException("invalid length");
                int digit = unit - '0';
                if (length > (Integer.MAX_VALUE - digit) / 10) throw new IllegalArgumentException("length overflow");
                length = length * 10 + digit; digits++;
            }
            if (digits == 0 || index == encoded.length()) throw new IllegalArgumentException("missing length/delimiter");
            int start = ++index;
            if (length > encoded.length() - start) throw new IllegalArgumentException("truncated body");
            words.add(encoded.substring(start, start + length)); index = start + length;
        }
        return List.copyOf(words);
    }
    /** Strict whole-token signed ASCII decimal; no whitespace or trailing suffix accepted. */
    public static int parseAsciiInt(String token) {
        if (token.isEmpty()) throw new NumberFormatException("empty token");
        int index = 0; boolean negative = token.charAt(0) == '-';
        if (negative || token.charAt(0) == '+') index++;
        if (index == token.length()) throw new NumberFormatException("missing digits");
        int limit = negative ? Integer.MIN_VALUE : -Integer.MAX_VALUE, result = 0;
        for (; index < token.length(); index++) {
            char unit = token.charAt(index);
            if (unit < '0' || unit > '9') throw new NumberFormatException("non-ASCII digit");
            int digit = unit - '0';
            if (result < limit / 10) throw new NumberFormatException("int overflow");
            result *= 10;
            if (result < limit + digit) throw new NumberFormatException("int overflow");
            result -= digit;
        }
        return negative ? result : -result;
    }
    /** Leading ASCII spaces, optional sign, longest decimal prefix, and signed-int clamping. */
    public static int parseClampedPrefix(String text) {
        int index = 0;
        while (index < text.length() && text.charAt(index) == ' ') index++;
        boolean negative = false;
        if (index < text.length() && (text.charAt(index) == '-' || text.charAt(index) == '+'))
            negative = text.charAt(index++) == '-';
        long limit = negative ? 2147483648L : 2147483647L, value = 0;
        while (index < text.length() && text.charAt(index) >= '0' && text.charAt(index) <= '9') {
            int digit = text.charAt(index++) - '0';
            if (value > (limit - digit) / 10) return negative ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            value = value * 10 + digit;
        }
        return (int) (negative ? -value : value);
    }
    public static boolean validBrackets(String text) {
        Deque<Character> expected = new ArrayDeque<>();
        for (int i = 0; i < text.length(); i++) {
            char unit = text.charAt(i);
            if (unit == '(') expected.push(')');
            else if (unit == '[') expected.push(']');
            else if (unit == '{') expected.push('}');
            else if (unit == ')' || unit == ']' || unit == '}') {
                if (expected.isEmpty() || expected.pop() != unit) return false;
            } else throw new IllegalArgumentException("brackets only");
        }
        return expected.isEmpty();
    }
    /** Java Character.isWhitespace separates words; output collapses separators to one space. */
    public static String reverseWords(String text) {
        List<String> words = new ArrayList<>(); int index = 0;
        while (index < text.length()) {
            while (index < text.length() && Character.isWhitespace(text.charAt(index))) index++;
            int start = index;
            while (index < text.length() && !Character.isWhitespace(text.charAt(index))) index++;
            if (start < index) words.add(text.substring(start, index));
        }
        Collections.reverse(words); return String.join(" ", words);
    }
    public static void main(String[] args) {
        System.out.println(longestCommonPrefix(List.of("flower", "flow", "flight")));
        System.out.println(isRotation("abcde", "cdeab"));
        char[] compressed = "aaabbc".toCharArray(); int size = compressRuns(compressed);
        System.out.println(new String(compressed, 0, size));
        System.out.println(decodeStrings(encodeStrings(List.of("", "a#b", "12"))));
        System.out.println(parseAsciiInt("-2147483648") + "/" + parseClampedPrefix("  -42tail"));
        System.out.println(validBrackets("([])")); System.out.println(reverseWords("  the sky\tis blue "));
    }
}
