import java.util.*;
class Solution {
    public boolean isValid(String s) {return balanced(s);}
    public static boolean balanced(String text) {
        ArrayDeque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '(' || c == '[' || c == '{') stack.push(c);
            else if (c == ')' || c == ']' || c == '}') {
                char expected = c == ')' ? '(' : c == ']' ? '[' : '{';
                if (stack.isEmpty() || stack.pop() != expected) return false;
            } else throw new IllegalArgumentException("non-delimiter");
        }
        return stack.isEmpty();
    }
}
