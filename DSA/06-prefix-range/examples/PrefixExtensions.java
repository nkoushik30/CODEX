import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/** Immutable prefix indexes and direct static range relations; all ranges half-open. */
public final class PrefixExtensions {
    private PrefixExtensions() { }
    public static long[] suffix(int[] values) {
        long[] result = new long[Math.addExact(values.length, 1)];
        for (int i = values.length - 1; i >= 0; i--) result[i] = result[i + 1] + values[i];
        return result;
    }
    public static long[] runningSums(int[] values) {
        long[] result = new long[values.length]; long sum = 0;
        for (int i = 0; i < values.length; i++) result[i] = sum += values[i];
        return result;
    }
    /** Throws if any required prefix product is outside long, even if a later zero would reset it. */
    public static long[] checkedPrefixProducts(int[] values) {
        long[] result = new long[Math.addExact(values.length, 1)]; result[0] = 1;
        for (int i = 0; i < values.length; i++) result[i + 1] = Math.multiplyExact(result[i], values[i]);
        return result;
    }
    public static int[] prefixXor(int[] values) {
        int[] result = new int[Math.addExact(values.length, 1)];
        for (int i = 0; i < values.length; i++) result[i + 1] = result[i] ^ values[i];
        return result;
    }
    public static int rangeXor(int[] prefix, int left, int right) {
        java.util.Objects.checkFromToIndex(left, right, prefix.length - 1); return prefix[right] ^ prefix[left];
    }
    public static List<Integer> equilibriumIndices(int[] values) {
        long total = 0, left = 0; for (int value : values) total += value;
        List<Integer> indices = new ArrayList<>();
        for (int i = 0; i < values.length; i++) {
            if (left == total - left - values[i]) indices.add(i);
            left += values[i];
        }
        return List.copyOf(indices);
    }
    public static final class LowercaseCounts {
        private final int[][] prefix;
        public LowercaseCounts(String text) {
            prefix = new int[Math.addExact(text.length(), 1)][26];
            for (int i = 0; i < text.length(); i++) {
                char symbol = text.charAt(i); if (symbol < 'a' || symbol > 'z') throw new IllegalArgumentException("lowercase a..z only");
                System.arraycopy(prefix[i], 0, prefix[i + 1], 0, 26); prefix[i + 1][symbol - 'a']++;
            }
        }
        public int count(char symbol, int left, int right) {
            java.util.Objects.checkFromToIndex(left, right, prefix.length - 1);
            if (symbol < 'a' || symbol > 'z') throw new IllegalArgumentException("lowercase a..z only");
            return prefix[right][symbol - 'a'] - prefix[left][symbol - 'a'];
        }
    }
    /** Exact products for zero-containing ranges; BigInteger arithmetic costs depend on bit length. */
    public static final class ProductIndex {
        private final BigInteger[] nonzero;
        private final int[] zeros;
        public ProductIndex(int[] values) {
            nonzero = new BigInteger[Math.addExact(values.length, 1)]; zeros = new int[nonzero.length]; nonzero[0] = BigInteger.ONE;
            for (int i = 0; i < values.length; i++) {
                zeros[i + 1] = zeros[i] + (values[i] == 0 ? 1 : 0);
                nonzero[i + 1] = values[i] == 0 ? nonzero[i] : nonzero[i].multiply(BigInteger.valueOf(values[i]));
            }
        }
        public BigInteger product(int left, int right) {
            java.util.Objects.checkFromToIndex(left, right, nonzero.length - 1);
            return zeros[right] > zeros[left] ? BigInteger.ZERO : nonzero[right].divide(nonzero[left]);
        }
    }
    /** Nonnegative input, target<=0 permits empty0; otherwise missing also returns0. */
    public static int minimumLengthByPrefixSearch(int[] values, long target) {
        for (int value : values) if (value < 0) throw new IllegalArgumentException("nonnegative input required");
        if (target <= 0) return 0;
        long[] prefix = PrefixPatterns.prefix(values); int best = 0;
        for (int start = 0; start < values.length; start++) {
            long wanted;
            try { wanted = Math.addExact(prefix[start], target); }
            catch (ArithmeticException tooLarge) { continue; }
            int low = start + 1, high = prefix.length;
            while (low < high) { int middle = low + (high - low) / 2; if (prefix[middle] < wanted) low = middle + 1; else high = middle; }
            if (low < prefix.length) { int length = low - start; best = best == 0 ? length : Math.min(best, length); }
        }
        return best;
    }
    public static void main(String[] args) {
        System.out.println(java.util.Arrays.toString(suffix(new int[]{3, -2, 4})));
        System.out.println(equilibriumIndices(new int[]{1, 7, 3, 6, 5, 6}));
        System.out.println(rangeXor(prefixXor(new int[]{5, 1, 5}), 1, 3));
        System.out.println(new LowercaseCounts("ababa").count('a', 1, 5));
        ProductIndex products = new ProductIndex(new int[]{2, 0, -3, 4});
        System.out.println(products.product(0, 3) + "/" + products.product(2, 4));
        System.out.println(minimumLengthByPrefixSearch(new int[]{2, 3, 1, 2, 4, 3}, 7));
    }
}
