import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public final class PrefixRangeChecks {
    private static int checks;
    private PrefixRangeChecks() { }
    private static void equal(Object actual, Object expected) { checks++; if (!actual.equals(expected)) throw new AssertionError(actual + " != " + expected); }
    private static long sum(int[] values, int left, int right) { long sum = 0; for (int i = left; i < right; i++) sum += values[i]; return sum; }
    public static void main(String[] args) {
        Random random = new Random(7601);
        for (int trial = 0; trial < 800; trial++) {
            int[] values = new int[random.nextInt(13)]; for (int i = 0; i < values.length; i++) values[i] = random.nextInt(11) - 5;
            long[] prefix = PrefixPatterns.prefix(values), suffix = PrefixExtensions.suffix(values), running = PrefixExtensions.runningSums(values);
            int[] xor = PrefixExtensions.prefixXor(values); PrefixExtensions.ProductIndex product = new PrefixExtensions.ProductIndex(values);
            for (int left = 0; left <= values.length; left++) {
                equal(prefix[left], sum(values, 0, left)); equal(suffix[left], sum(values, left, values.length));
                if (left < values.length) equal(running[left], sum(values, 0, left + 1));
                for (int right = left; right <= values.length; right++) {
                    int expectedXor = 0; BigInteger expectedProduct = BigInteger.ONE;
                    for (int i = left; i < right; i++) { expectedXor ^= values[i]; expectedProduct = expectedProduct.multiply(BigInteger.valueOf(values[i])); }
                    equal(PrefixPatterns.rangeSum(prefix, left, right), sum(values, left, right));
                    equal(PrefixExtensions.rangeXor(xor, left, right), expectedXor); equal(product.product(left, right), expectedProduct);
                }
            }
            List<Integer> equilibrium = new ArrayList<>();
            for (int i = 0; i < values.length; i++) if (sum(values, 0, i) == sum(values, i + 1, values.length)) equilibrium.add(i);
            equal(PrefixExtensions.equilibriumIndices(values), equilibrium);
            long target = random.nextInt(21) - 10, expectedCount = 0;
            for (int left = 0; left < values.length; left++) for (int right = left + 1; right <= values.length; right++) if (sum(values, left, right) == target) expectedCount++;
            equal(PrefixPatterns.countSubarrays(values, target), expectedCount);
            int[] nonnegative = values.clone(); for (int i = 0; i < nonnegative.length; i++) nonnegative[i] = Math.abs(nonnegative[i]);
            int minimum = 0;
            if (target > 0) for (int left = 0; left < values.length; left++) for (int right = left + 1; right <= values.length; right++)
                if (sum(nonnegative, left, right) >= target && (minimum == 0 || right - left < minimum)) minimum = right - left;
            equal(PrefixExtensions.minimumLengthByPrefixSearch(nonnegative, target), minimum);
            StringBuilder text = new StringBuilder(); for (int i = random.nextInt(13); i > 0; i--) text.append((char) ('a' + random.nextInt(4)));
            PrefixExtensions.LowercaseCounts counts = new PrefixExtensions.LowercaseCounts(text.toString());
            for (int left = 0; left <= text.length(); left++) for (int right = left; right <= text.length(); right++) for (char symbol = 'a'; symbol <= 'd'; symbol++) {
                int count = 0; for (int i = left; i < right; i++) if (text.charAt(i) == symbol) count++;
                equal(counts.count(symbol, left, right), count);
            }
        }
        for (int[] values : new int[][]{{Integer.MIN_VALUE, -1}, {Integer.MAX_VALUE, Integer.MAX_VALUE, 3}, {Integer.MAX_VALUE, Integer.MAX_VALUE, 3, 0}, {0, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE}}) {
            BigInteger expected = BigInteger.ONE; long[] products = new long[values.length + 1]; products[0] = 1; boolean fits = true;
            for (int i = 0; i < values.length; i++) {
                expected = expected.multiply(BigInteger.valueOf(values[i]));
                if (expected.compareTo(BigInteger.valueOf(Long.MIN_VALUE)) < 0 || expected.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) fits = false;
                if (fits) products[i + 1] = expected.longValue();
            }
            if (fits) equal(Arrays.equals(PrefixExtensions.checkedPrefixProducts(values), products), true);
            else { try { PrefixExtensions.checkedPrefixProducts(values); throw new AssertionError(); } catch (ArithmeticException expectedFailure) { checks++; } }
        }
        equal(PrefixPatterns.countSubarrays(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}, Long.MAX_VALUE), 0L);
        equal(PrefixExtensions.minimumLengthByPrefixSearch(new int[]{1, 2}, Long.MAX_VALUE), 0);
        equal(new PrefixExtensions.ProductIndex(new int[]{2, 0, -3, 4}).product(2, 4), BigInteger.valueOf(-12));
        try { new PrefixExtensions.LowercaseCounts("A"); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
        try { PrefixExtensions.rangeXor(new int[]{0}, 0, 1); throw new AssertionError(); } catch (IndexOutOfBoundsException expected) { checks++; }
        try { PrefixExtensions.minimumLengthByPrefixSearch(new int[]{-1}, 1); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
        System.out.println("Prefix range / product / frequency / search oracle checks passed: " + checks);
    }
}
