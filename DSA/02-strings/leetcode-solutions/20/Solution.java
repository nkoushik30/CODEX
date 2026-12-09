import java.util.*;

/** Original standalone adapter; online acceptance unverified. */
class Solution {
    public boolean isValid(String s) { return h_validBrackets(s); }

    public static boolean h_validBrackets(String text) {
        Deque<Character> expected = new ArrayDeque<>();
        for (int i = 0; i < text.length(); i++) {
            char unit = text.charAt(i);
            if (unit == '(') expected.push(')');
            else if (unit == '[') expected.push(']');
            else if (unit == '{') expected.push('}');
            else if (unit == ')' || unit == ']' || unit == '}') {
                if (expected.isEmpty() || expected.pop() != unit) return false;
            } else throw new IllegalArgumentException("brackets only");
        }
        return expected.isEmpty();
    }
}
