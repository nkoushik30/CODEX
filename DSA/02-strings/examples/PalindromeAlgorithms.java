/** Manacher radii over UTF-16 units, using inclusive [left,right] mirrored windows. */
public final class PalindromeAlgorithms {
    private PalindromeAlgorithms() { }
    /** odd[i] includes its center; even[i] counts pairs around the gap before i. */
    public record Radii(int[] odd, int[] even) { }
    public static Radii manacher(String text) {
        int length = text.length(); int[] odd = new int[length], even = new int[length];
        for (int i = 0, left = 0, right = -1; i < length; i++) {
            int radius = i > right ? 1 : Math.min(odd[left + (right - i)], right - i + 1);
            while (radius <= i && radius < length - i
                    && text.charAt(i - radius) == text.charAt(i + radius)) radius++;
            odd[i] = radius;
            if (i + radius - 1 > right) { left = i - radius + 1; right = i + radius - 1; }
        }
        for (int i = 0, left = 0, right = -1; i < length; i++) {
            int radius = i > right ? 0 : Math.min(even[left + (right - i + 1)], right - i + 1);
            while (radius < i && radius < length - i
                    && text.charAt(i - radius - 1) == text.charAt(i + radius)) radius++;
            even[i] = radius;
            if (i + radius - 1 > right) { left = i - radius; right = i + radius - 1; }
        }
        return new Radii(odd, even);
    }
    public static String longestPalindrome(String text) {
        Radii radii = manacher(text); int bestStart = 0, bestLength = 0;
        for (int i = 0; i < text.length(); i++) {
            int oddLength = radii.odd()[i] + (radii.odd()[i] - 1), oddStart = i - radii.odd()[i] + 1;
            if (oddLength > bestLength || oddLength == bestLength && oddStart < bestStart) {
                bestStart = oddStart; bestLength = oddLength;
            }
            int evenLength = radii.even()[i] + radii.even()[i], evenStart = i - radii.even()[i];
            if (evenLength > bestLength || evenLength == bestLength && evenStart < bestStart) {
                bestStart = evenStart; bestLength = evenLength;
            }
        }
        return text.substring(bestStart, bestStart + bestLength);
    }
    public static long countPalindromes(String text) {
        Radii radii = manacher(text); long count = 0;
        for (int radius : radii.odd()) count += radius;
        for (int radius : radii.even()) count += radius;
        return count;
    }
    public static void main(String[] args) {
        Radii radii = manacher("abba");
        System.out.println(java.util.Arrays.toString(radii.odd()));
        System.out.println(java.util.Arrays.toString(radii.even()));
        System.out.println(longestPalindrome("babad") + "/" + countPalindromes("abba"));
    }
}
