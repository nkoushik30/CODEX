import java.util.*;

/** Original standalone adapter; online acceptance unverified. */
class Solution {
    public boolean isSubsequence(String s, String t) { return h_isSubsequence(s,t); }

    public static boolean h_isSubsequence(String candidate, String text) {
        int next = 0;
        for (int i = 0; i < text.length() && next < candidate.length(); i++)
            if (candidate.charAt(next) == text.charAt(i)) next++;
        return next == candidate.length();
    }
}
