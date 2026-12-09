import java.util.*;

/** Original standalone adapter; online acceptance unverified. */
class Solution {
    public int myAtoi(String s) { return h_parseClampedPrefix(s); }

    public static int h_parseClampedPrefix(String text) {
        int index = 0;
        while (index < text.length() && text.charAt(index) == ' ') index++;
        boolean negative = false;
        if (index < text.length() && (text.charAt(index) == '-' || text.charAt(index) == '+'))
            negative = text.charAt(index++) == '-';
        long limit = negative ? 2147483648L : 2147483647L, value = 0;
        while (index < text.length() && text.charAt(index) >= '0' && text.charAt(index) <= '9') {
            int digit = text.charAt(index++) - '0';
            if (value > (limit - digit) / 10) return negative ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            value = value * 10 + digit;
        }
        return (int) (negative ? -value : value);
    }
}
