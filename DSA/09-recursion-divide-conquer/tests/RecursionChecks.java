import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalInt;
import java.util.Random;

public final class RecursionChecks {
    private static int checks;
    private RecursionChecks() { }
    private static void equal(Object actual, Object expected) { checks++; if (!actual.equals(expected)) throw new AssertionError(actual + " != " + expected); }
    public static void main(String[] args) {
        BigInteger expectedFactorial = BigInteger.ONE;
        for (int n = 0; n <= 60; n++) {
            if (n > 0) expectedFactorial = expectedFactorial.multiply(BigInteger.valueOf(n));
            equal(RecursionLab.factorial(n), expectedFactorial); equal(RecursionLab.factorialParameterized(n), expectedFactorial); equal(RecursionLab.factorialIterative(n), expectedFactorial);
        }
        for (int n = 0; n <= 100; n++) {
            equal(RecursionLab.isEvenRecursive(n), n % 2 == 0); equal(RecursionLab.isOddRecursive(n), n % 2 == 1); equal(RecursionLab.isEvenIterative(n), n % 2 == 0);
        }
        Random random = new Random(7901); char[] alphabet = {'a', 'b', '#', '\0', '\uD83D', '\uDE00'};
        for (int trial = 0; trial < 400; trial++) {
            int[] values = new int[random.nextInt(30)]; long sum = 0; int maximum = Integer.MIN_VALUE;
            for (int i = 0; i < values.length; i++) { values[i] = random.nextInt(101) - 50; sum += values[i]; maximum = Math.max(maximum, values[i]); }
            int[] saved = values.clone();
            equal(RecursionLab.linearSumFunctional(values), sum); equal(RecursionLab.linearSumParameterized(values), sum);
            equal(RecursionLab.sumIterative(values), sum); equal(RecursionLab.divideSum(values), sum); equal(RecursionLab.sumWithFrames(values), sum);
            equal(RecursionLab.maximum(values), values.length == 0 ? OptionalInt.empty() : OptionalInt.of(maximum)); equal(Arrays.equals(values, saved), true);
            StringBuilder builder = new StringBuilder(); for (int i = random.nextInt(12); i > 0; i--) builder.append(alphabet[random.nextInt(alphabet.length)]);
            String text = builder.toString(); char[] reverse = new char[text.length()]; for (int i = 0; i < reverse.length; i++) reverse[i] = text.charAt(text.length() - 1 - i);
            equal(RecursionLab.reverseUnits(text), new String(reverse)); equal(RecursionLab.reverseUnitsIterative(text), new String(reverse)); equal(RecursionLab.palindromeUnits(text), text.equals(new String(reverse)));
        }
        for (int trial = 0; trial < 120; trial++) {
            int length = random.nextInt(9); int[] values = new int[length]; StringBuilder text = new StringBuilder();
            for (int i = 0; i < length; i++) { values[i] = random.nextInt(4) - 2; text.append(alphabet[random.nextInt(alphabet.length)]); }
            List<List<Integer>> subsets = new ArrayList<>(); List<String> subsequences = new ArrayList<>();
            for (int mask = 0; mask < 1 << length; mask++) {
                List<Integer> selected = new ArrayList<>(); StringBuilder part = new StringBuilder();
                for (int i = 0; i < length; i++) if ((mask & 1 << (length - 1 - i)) != 0) { selected.add(values[i]); part.append(text.charAt(i)); }
                subsets.add(List.copyOf(selected)); subsequences.add(part.toString());
            }
            equal(RecursionLab.subsets(values, 1 << length), subsets); equal(RecursionLab.subsequences(text.toString(), 1 << length), subsequences);
        }
        equal(RecursionLab.subsequences("aa", 4), List.of("", "a", "a", "aa"));
        equal(RecursionLab.subsets(new int[]{}, 1), List.of(List.of()));
        equal(RecursionLab.maximum(new int[]{Integer.MIN_VALUE}), OptionalInt.of(Integer.MIN_VALUE));
        equal(RecursionLab.divideSum(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE}), 4294967294L);
        equal(RecursionLab.sumWithFrames(new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE}), -4294967296L);
        int[] deep = new int[20000]; Arrays.fill(deep, 1);
        equal(RecursionLab.sumWithFrames(deep), 20000L); equal(RecursionLab.divideSum(deep), 20000L); equal(RecursionLab.sumIterative(deep), 20000L);
        equal(RecursionLab.reverseUnitsIterative("a".repeat(20000) + "b"), "b" + "a".repeat(20000));
        try { RecursionLab.subsequences("", 0); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
        try { RecursionLab.subsets(new int[10], 1000); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
        try { RecursionLab.factorial(-1); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
        try { RecursionLab.isOddRecursive(-1); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
        try { RecursionLab.subsets(new int[]{1}, 2).get(0).add(99); throw new AssertionError(); } catch (UnsupportedOperationException expected) { checks++; }
        System.out.println("Recursion / positional-generation / explicit-frame oracle checks passed: " + checks);
    }
}
