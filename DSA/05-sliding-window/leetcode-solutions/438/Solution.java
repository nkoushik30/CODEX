import java.util.*;
class Solution {
    public List<Integer> findAnagrams(String s,String p) { return h_permutationStarts(p,s); }
    public static java.util.List<Integer> h_permutationStarts(String pattern, String text) {
        java.util.List<Integer> starts = new java.util.ArrayList<>();
        h_visitPermutationStarts(pattern, text, index -> { starts.add(index); return false; });
        return java.util.List.copyOf(starts);
    }
    private static boolean h_visitPermutationStarts(String pattern, String text, java.util.function.IntPredicate visitor) {
        if (pattern.isEmpty()) {
            for (int i = 0; i <= text.length(); i++) if (visitor.test(i)) return true;
            return false;
        }
        if (pattern.length() > text.length()) return false;
        int[] need = new int[Character.MAX_VALUE + 1];
        for (int i = 0; i < pattern.length(); i++) need[pattern.charAt(i)]++;
        int left = 0, remaining = pattern.length();
        for (int right = 0; right < text.length(); right++) {
            char incoming = text.charAt(right);
            if (need[incoming] > 0) remaining--;
            need[incoming]--;
            if (right - left + 1 > pattern.length()) {
                char outgoing = text.charAt(left++);
                if (++need[outgoing] > 0) remaining++;
            }
            if (remaining == 0 && right - left + 1 == pattern.length() && visitor.test(left)) return true;
        }
        return false;
    }
}
