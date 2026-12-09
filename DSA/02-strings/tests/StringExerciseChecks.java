import java.util.ArrayList;
import java.util.List;

public final class StringExerciseChecks {
    private static int checks;
    private StringExerciseChecks() { }
    private static void equal(Object actual, Object expected) {
        checks++; if (!actual.equals(expected)) throw new AssertionError(actual + " != " + expected);
    }
    public static void main(String[] args) {
        for (int length = 0; length <= 8; length++) for (int mask = 0; mask < 1 << length; mask++) {
            StringBuilder builder = new StringBuilder();
            for (int i = 0; i < length; i++) builder.append((mask & 1 << i) == 0 ? 'a' : 'b');
            String text = builder.toString(); boolean repeated = false; List<Integer> borders = new ArrayList<>();
            for (int size = 1; size < length; size++) {
                if (text.substring(0, size).equals(text.substring(length - size))) borders.add(size);
                if (length % size == 0 && text.substring(0, size).repeat(length / size).equals(text)) repeated = true;
            }
            equal(StringExercises.repeatedBlock(text), repeated);
            equal(StringExercises.properBorders(text), borders);
            PalindromeAlgorithms.Radii radii = PalindromeAlgorithms.manacher(text);
            StringSearch.PolynomialHash hash = new StringSearch.PolynomialHash(text, 2, 5);
            for (int left = 0; left <= length; left++) for (int right = left; right <= length; right++) {
                boolean palindrome = true;
                for (int a = left, b = right - 1; a < b; a++, b--) palindrome &= text.charAt(a) == text.charAt(b);
                equal(StringExercises.palindromeRange(radii, left, right), palindrome);
                for (int other = 0; other + right - left <= length; other++)
                    equal(StringExercises.equalRanges(text, hash, left, right, other, other + right - left),
                        text.substring(left, right).equals(text.substring(other, other + right - left)));
            }
        }
        StringSearch.PolynomialHash collision = new StringSearch.PolynomialHash("af", 2, 5);
        equal(StringExercises.equalRanges("af", collision, 0, 1, 1, 2), false);
        equal(StringExercises.equalRanges("af", collision, 0, 0, 0, 1), false);
        try { StringExercises.palindromeRange(PalindromeAlgorithms.manacher("a"), -1, 1); throw new AssertionError(); }
        catch (IndexOutOfBoundsException expected) { checks++; }
        try { StringExercises.equalRanges("af", collision, 0, 1, 0, 3); throw new AssertionError(); }
        catch (IndexOutOfBoundsException expected) { checks++; }
        System.out.println("String exercise oracle checks passed: " + checks);
    }
}
