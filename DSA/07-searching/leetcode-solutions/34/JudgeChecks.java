import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {Solution s=new Solution();if(!Arrays.equals(s.searchRange(new int[]{5,7,7,8,8,10},8),new int[]{3,4}) || !Arrays.equals(s.searchRange(new int[]{},1),new int[]{-1,-1}))throw new AssertionError();System.out.println("Search adapter 34 interface checks passed");}
}
