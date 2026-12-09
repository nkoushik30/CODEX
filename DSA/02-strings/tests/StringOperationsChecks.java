import java.math.BigInteger;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public final class StringOperationsChecks {
    private static int checks;
    private StringOperationsChecks() { }
    private static void equal(Object actual, Object expected) {
        checks++; if (!actual.equals(expected)) throw new AssertionError(actual + " != " + expected);
    }
    private static void rejects(Runnable operation) {
        try { operation.run(); throw new AssertionError("expected rejection"); }
        catch (IllegalArgumentException expected) { checks++; }
    }
    private static String uniqueOracle(String text) {
        String best = "";
        for (int start = 0; start < text.length(); start++) {
            Set<Character> seen = new HashSet<>();
            for (int end = start; end < text.length() && seen.add(text.charAt(end)); end++)
                if (end - start + 1 > best.length()) best = text.substring(start, end + 1);
        }
        return best;
    }
    private static Map<Character,Integer> counts(String text) {
        Map<Character,Integer> result = new HashMap<>();
        for (int i = 0; i < text.length(); i++) result.merge(text.charAt(i), 1, Integer::sum);
        return result;
    }
    private static String windowOracle(String source, String target) {
        if (target.isEmpty()) return "";
        Map<Character,Integer> wanted = counts(target); String best = null;
        for (int start = 0; start < source.length(); start++) for (int end = start + 1; end <= source.length(); end++) {
            String part = source.substring(start, end); Map<Character,Integer> have = counts(part);
            boolean covers = wanted.entrySet().stream().allMatch(e -> have.getOrDefault(e.getKey(), 0) >= e.getValue());
            if (covers && (best == null || part.length() < best.length())) best = part;
        }
        return best == null ? "" : best;
    }
    private static boolean subsequenceOracle(String candidate, String text) {
        for (int mask = 0; mask < 1 << text.length(); mask++) {
            StringBuilder part = new StringBuilder();
            for (int i = 0; i < text.length(); i++) if ((mask & 1 << i) != 0) part.append(text.charAt(i));
            if (part.toString().equals(candidate)) return true;
        }
        return false;
    }
    private static String compressionOracle(String text) {
        List<Character> symbols = new ArrayList<>(); List<Integer> lengths = new ArrayList<>();
        for (int i = 0; i < text.length(); i++) {
            char unit = text.charAt(i); int last = symbols.size() - 1;
            if (last >= 0 && symbols.get(last) == unit) lengths.set(last, lengths.get(last) + 1);
            else { symbols.add(unit); lengths.add(1); }
        }
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < symbols.size(); i++) {
            result.append(symbols.get(i)); if (lengths.get(i) > 1) result.append(lengths.get(i));
        }
        return result.toString();
    }
    private static String randomWord(Random random, int length, char[] alphabet) {
        StringBuilder word = new StringBuilder();
        for (int i = 0; i < length; i++) word.append(alphabet[random.nextInt(alphabet.length)]);
        return word.toString();
    }
    public static void main(String[] args) {
        String face = "\uD83D\uDE00";
        equal(StringBasics.isWellFormedUtf16(face), true);
        equal(StringBasics.palindromeUnits(face), false); equal(StringBasics.palindromeCodePoints(face), true);
        equal(StringBasics.reverseCodePoints("a" + face + "b"), "b" + face + "a");
        equal(Integer.signum(face.compareTo("\uE000")), -1);
        equal(StringBasics.compareCodePoints(face, "\uE000"), 1);
        equal(StringBasics.compareCodePoints("a", "ab"), -1);
        equal(StringBasics.compareCodePoints("ab", "a"), 1);
        equal(StringBasics.isAnagramCodePoints("é", "e\u0301"), false);
        equal(Normalizer.normalize("e\u0301", Normalizer.Form.NFC), "é");
        for (String malformed : List.of("\uD83D", "\uDE00", "a\uD83Db", "\uDE00\uD83D")) {
            equal(StringBasics.isWellFormedUtf16(malformed), false);
            rejects(() -> StringBasics.codePointFrequencies(malformed));
            rejects(() -> StringBasics.reverseCodePoints(malformed));
        }
        StringBuilder builder = new StringBuilder("ab"); String snapshot = builder.toString(); builder.append('c');
        equal(snapshot, "ab"); equal(builder.toString(), "abc");
        equal(StringOperations.longestCommonPrefix(new java.util.LinkedList<>(List.of("flower", "flow", "flight"))), "fl");
        Random random = new Random(1702); char[] alphabet = {'a', 'b', 'c', '#', '1', '\0', '\uD83D', '\uDE00'};
        for (int trial = 0; trial < 600; trial++) {
            String text = randomWord(random, random.nextInt(10), alphabet);
            String pattern = randomWord(random, random.nextInt(5), alphabet);
            equal(StringWindows.longestUniqueSubstring(text), uniqueOracle(text));
            equal(StringWindows.minimumWindow(text, pattern), windowOracle(text, pattern));
            equal(StringOperations.isSubsequence(pattern, text), subsequenceOracle(pattern, text));
            boolean rotation = false;
            if (text.length() == pattern.length()) for (int start = 0; start <= text.length(); start++)
                rotation |= (text.substring(start) + text.substring(0, start)).equals(pattern);
            equal(StringOperations.isRotation(text, pattern), rotation);
            char[] units = text.toCharArray(); int length = StringOperations.compressRuns(units);
            equal(new String(units, 0, length), compressionOracle(text));
            List<String> words = List.of(text, "", pattern, "#12", face);
            equal(StringOperations.decodeStrings(StringOperations.encodeStrings(words)), words);
            String prefix = "";
            for (int size = 0; size <= Math.min(text.length(), pattern.length()); size++)
                if (text.substring(0, size).equals(pattern.substring(0, size))) prefix = text.substring(0, size);
            equal(StringOperations.longestCommonPrefix(List.of(text, pattern)), prefix);
            String valid = randomWord(random, random.nextInt(20), new char[]{'a', 'b', 'é'});
            valid += face.repeat(random.nextInt(3));
            equal(StringBasics.isAnagramCodePoints(valid, StringBasics.reverseCodePoints(valid)), true);
            equal(StringBasics.isAnagramCodePoints(valid, pattern.replace('\uD83D', 'x').replace('\uDE00', 'x')),
                StringBasics.isAnagramBySorting(valid, pattern.replace('\uD83D', 'x').replace('\uDE00', 'x')));
            int sum = 0; for (int frequency : StringBasics.unitFrequencies(text)) sum += frequency;
            equal(sum, text.length());
        }
        equal(StringWindows.minimumWindow("ADOBECODEBANC", "ABC"), "BANC");
        equal(StringWindows.minimumWindow("aa", "aa"), "aa");
        equal(StringWindows.longestUniqueSubstring("abba"), "ab");
        equal(StringOperations.decodeStrings(""), List.of());
        equal(StringOperations.decodeStrings("0#"), List.of(""));
        equal(StringOperations.decodeStrings("0001##"), List.of("#"));
        for (String malformed : List.of("#", "1", "-1#a", "2#a", "1#a1", "2147483648#", "1x#a"))
            rejects(() -> StringOperations.decodeStrings(malformed));
        equal(StringOperations.longestCommonPrefix(List.of()), "");
        for (int i = 0; i < 20000; i++) {
            int value = random.nextInt(); String token = Integer.toString(value);
            equal(StringOperations.parseAsciiInt(token), value);
            equal(StringOperations.parseClampedPrefix("  " + token + "suffix"), value);
        }
        for (String invalid : List.of("", "+", "-", " 1", "1 ", "1a", "١", "2147483648", "-2147483649"))
            rejects(() -> StringOperations.parseAsciiInt(invalid));
        for (String token : List.of("2147483648", "-2147483649", "999999999999999999999", "-999999999999999999999")) {
            BigInteger value = new BigInteger(token);
            int expected = value.max(BigInteger.valueOf(Integer.MIN_VALUE)).min(BigInteger.valueOf(Integer.MAX_VALUE)).intValue();
            equal(StringOperations.parseClampedPrefix(token), expected);
        }
        equal(StringOperations.parseClampedPrefix("\t42"), 0);
        equal(StringOperations.parseClampedPrefix("  +0012tail"), 12);
        equal(StringOperations.parseClampedPrefix("+-12"), 0);
        equal(StringOperations.parseAsciiInt("-2147483648"), Integer.MIN_VALUE);
        equal(StringOperations.parseAsciiInt("+2147483647"), Integer.MAX_VALUE);
        for (String valid : List.of("", "()[]{}", "([{}])")) equal(StringOperations.validBrackets(valid), true);
        for (String invalid : List.of("(", ")(", "([)]", "(()")) equal(StringOperations.validBrackets(invalid), false);
        rejects(() -> StringOperations.validBrackets("x"));
        equal(StringOperations.reverseWords("  the sky\tis blue\n"), "blue is sky the");
        equal(StringOperations.reverseWords(" \t"), "");
        equal(StringOperations.reverseWords(face), face);
        char[] longRun = "a".repeat(123).toCharArray();
        equal(new String(longRun, 0, StringOperations.compressRuns(longRun)), "a123");
        System.out.println("String operations / windows oracle checks passed: " + checks);
    }
}
