import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {Solution s=new Solution();if(!s.decodeString("3[a2[c]]").equals("accaccacc")||!s.decodeString("2[abc]3[cd]ef").equals("abcabccdcdcdef"))throw new AssertionError();System.out.println("Stack adapter 394 interface checks passed");}
}
