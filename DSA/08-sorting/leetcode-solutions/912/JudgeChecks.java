import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {Solution s=new Solution();if(!Arrays.equals(s.sortArray(new int[]{5,2,3,1}),new int[]{1,2,3,5}) || !Arrays.equals(s.sortArray(new int[]{}),new int[]{}))throw new AssertionError();System.out.println("Sort adapter 912 interface checks passed");}
}
