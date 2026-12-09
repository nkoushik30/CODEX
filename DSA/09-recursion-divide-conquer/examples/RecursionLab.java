import java.math.BigInteger;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.OptionalInt;

/** Explicit base/progress/state contracts; ordinary Java tail calls are not guaranteed stack-free. */
public final class RecursionLab {
    private RecursionLab() { }
    private static void nonnegative(int value) { if (value < 0) throw new IllegalArgumentException("nonnegative argument required"); }
    public static BigInteger factorial(int n) {
        nonnegative(n); return n == 0 ? BigInteger.ONE : BigInteger.valueOf(n).multiply(factorial(n - 1));
    }
    public static BigInteger factorialParameterized(int n) { nonnegative(n); return factorialTail(n, BigInteger.ONE); }
    private static BigInteger factorialTail(int remaining, BigInteger accumulated) {
        return remaining == 0 ? accumulated : factorialTail(remaining - 1, accumulated.multiply(BigInteger.valueOf(remaining)));
    }
    public static BigInteger factorialIterative(int n) {
        nonnegative(n); BigInteger result = BigInteger.ONE;
        for (int value = 2; value <= n; value++) { result = result.multiply(BigInteger.valueOf(value)); if (value == n) break; }
        return result;
    }
    public static boolean isEvenRecursive(int n) { nonnegative(n); return n == 0 || isOddRecursive(n - 1); }
    public static boolean isOddRecursive(int n) { nonnegative(n); return n != 0 && isEvenRecursive(n - 1); }
    public static boolean isEvenIterative(int n) { nonnegative(n); return (n & 1) == 0; }
    public static long linearSumFunctional(int[] values) { return sumFunctional(values, 0); }
    private static long sumFunctional(int[] values, int index) {
        return index == values.length ? 0 : values[index] + sumFunctional(values, index + 1);
    }
    public static long linearSumParameterized(int[] values) { return sumParameterized(values, 0, 0); }
    private static long sumParameterized(int[] values, int index, long accumulated) {
        return index == values.length ? accumulated : sumParameterized(values, index + 1, accumulated + values[index]);
    }
    public static long sumIterative(int[] values) { long sum = 0; for (int value : values) sum += value; return sum; }
    public static long divideSum(int[] values) { return sumRange(values, 0, values.length); }
    private static long sumRange(int[] values, int low, int high) {
        if (low == high) return 0;
        if (high - low == 1) return values[low];
        int middle = low + (high - low) / 2; return sumRange(values, low, middle) + sumRange(values, middle, high);
    }
    public static OptionalInt maximum(int[] values) { return values.length == 0 ? OptionalInt.empty() : OptionalInt.of(maximumFrom(values, 0)); }
    private static int maximumFrom(int[] values, int index) { return index + 1 == values.length ? values[index] : Math.max(values[index], maximumFrom(values, index + 1)); }
    /** Raw UTF-16 units, not code points or grapheme clusters. */
    public static String reverseUnits(String text) { char[] units = text.toCharArray(); reverse(units, 0, units.length - 1); return new String(units); }
    public static String reverseUnitsIterative(String text) {
        char[] units = text.toCharArray();
        for (int left = 0, right = units.length - 1; left < right; left++, right--) {
            char saved = units[left]; units[left] = units[right]; units[right] = saved;
        }
        return new String(units);
    }
    private static void reverse(char[] units, int left, int right) {
        if (left >= right) return;
        char saved = units[left]; units[left] = units[right]; units[right] = saved; reverse(units, left + 1, right - 1);
    }
    public static boolean palindromeUnits(String text) { return palindrome(text, 0, text.length() - 1); }
    private static boolean palindrome(String text, int left, int right) {
        return left >= right || text.charAt(left) == text.charAt(right) && palindrome(text, left + 1, right - 1);
    }
    private static void outputBudget(int length, int maximumResults) {
        if (maximumResults < 1) throw new IllegalArgumentException("budget must include the empty result");
        int count = 1;
        for (int i = 0; i < length; i++) {
            if (count > maximumResults / 2) throw new IllegalArgumentException("positional output exceeds budget"); count *= 2;
        }
    }
    /** Positional subsequences, exclude-first order; equal-content outputs retain multiplicity. */
    public static List<String> subsequences(String text, int maximumResults) {
        outputBudget(text.length(), maximumResults); List<String> result = new ArrayList<>();
        subsequencesAt(text, 0, new StringBuilder(), result); return List.copyOf(result);
    }
    private static void subsequencesAt(String text, int index, StringBuilder path, List<String> result) {
        if (index == text.length()) { result.add(path.toString()); return; }
        subsequencesAt(text, index + 1, path, result);
        int oldLength = path.length(); path.append(text.charAt(index)); subsequencesAt(text, index + 1, path, result); path.setLength(oldLength);
    }
    public static List<List<Integer>> subsets(int[] values, int maximumResults) {
        outputBudget(values.length, maximumResults); List<List<Integer>> result = new ArrayList<>();
        subsetsAt(values, 0, new ArrayList<>(), result); return List.copyOf(result);
    }
    private static void subsetsAt(int[] values, int index, List<Integer> path, List<List<Integer>> result) {
        if (index == values.length) { result.add(List.copyOf(path)); return; }
        subsetsAt(values, index + 1, path, result);
        path.add(values[index]); subsetsAt(values, index + 1, path, result); path.remove(path.size() - 1);
    }
    private record SumFrame(int low, int high, boolean expanded) { }
    public static long sumWithFrames(int[] values) {
        Deque<SumFrame> frames = new ArrayDeque<>(); Deque<Long> returned = new ArrayDeque<>(); frames.push(new SumFrame(0, values.length, false));
        while (!frames.isEmpty()) {
            SumFrame frame = frames.pop(); int length = frame.high() - frame.low();
            if (length == 0) returned.push(0L);
            else if (length == 1) returned.push((long) values[frame.low()]);
            else if (frame.expanded()) { long right = returned.pop(), left = returned.pop(); returned.push(left + right); }
            else {
                int middle = frame.low() + length / 2;
                frames.push(new SumFrame(frame.low(), frame.high(), true));
                frames.push(new SumFrame(middle, frame.high(), false)); frames.push(new SumFrame(frame.low(), middle, false));
            }
        }
        if (returned.size() != 1) throw new IllegalStateException("invalid return simulation"); return returned.pop();
    }
    public static void main(String[] args) {
        System.out.println(factorial(5) + "/" + factorialParameterized(5) + "/" + factorialIterative(5));
        System.out.println(isEvenRecursive(6)); System.out.println(divideSum(new int[]{3, -2, 4}) + "/" + sumWithFrames(new int[]{3, -2, 4}));
        System.out.println(reverseUnits("abc") + "/" + palindromeUnits("abba"));
        System.out.println(subsequences("ab", 4)); System.out.println(subsets(new int[]{1, 2}, 4));
    }
}
