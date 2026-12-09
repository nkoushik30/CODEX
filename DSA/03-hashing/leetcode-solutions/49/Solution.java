import java.util.*;
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) { return h_groupLowercaseAnagrams(Arrays.asList(strs)); }
    public static List<List<String>> h_groupLowercaseAnagrams(List<String> words) {
        Map<String,List<String>> groups = new LinkedHashMap<>();
        for (String word : words) {
            int[] counts = new int[26];
            for (int i = 0; i < word.length(); i++) {
                char symbol = word.charAt(i);
                if (symbol < 'a' || symbol > 'z') throw new IllegalArgumentException("lowercase a..z only");
                counts[symbol - 'a']++;
            }
            String canonical = Arrays.toString(counts);
            groups.computeIfAbsent(canonical, ignored -> new ArrayList<>()).add(word);
        }
        return groups.values().stream().map(List::copyOf).toList();
    }
}
