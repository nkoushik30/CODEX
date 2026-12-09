import java.util.*;

/** Original standalone adapter; online acceptance unverified. */
class Solution {
    public String reverseWords(String s) { return h_reverseWords(s); }

    public static String h_reverseWords(String text) {
        List<String> words = new ArrayList<>(); int index = 0;
        while (index < text.length()) {
            while (index < text.length() && Character.isWhitespace(text.charAt(index))) index++;
            int start = index;
            while (index < text.length() && !Character.isWhitespace(text.charAt(index))) index++;
            if (start < index) words.add(text.substring(start, index));
        }
        Collections.reverse(words); return String.join(" ", words);
    }
}
