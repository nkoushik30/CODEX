import java.util.*;

/** Original standalone adapter; online acceptance unverified. */
class Solution {
    public String longestCommonPrefix(String[] strs) { return h_longestCommonPrefix(Arrays.asList(strs)); }

    public static String h_longestCommonPrefix(List<String> words) {
        for (String word : words) java.util.Objects.requireNonNull(word);
        if (words.isEmpty()) return "";
        String first = words.get(0);
        for (int i = 0; i < first.length(); i++)
            for (String word : words)
                if (i >= word.length() || first.charAt(i) != word.charAt(i))
                    return first.substring(0, i);
        return first;
    }
}
