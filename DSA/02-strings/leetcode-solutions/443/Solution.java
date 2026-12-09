import java.util.*;

/** Original standalone adapter; online acceptance unverified. */
class Solution {
    public int compress(char[] chars) { return h_compressRuns(chars); }

    public static int h_compressRuns(char[] units) {
        int read = 0, write = 0;
        while (read < units.length) {
            int end = read + 1;
            while (end < units.length && units[end] == units[read]) end++;
            units[write++] = units[read]; int count = end - read;
            if (count > 1) {
                String digits = Integer.toString(count);
                for (int i = 0; i < digits.length(); i++) units[write++] = digits.charAt(i);
            }
            read = end;
        }
        return write;
    }
}
