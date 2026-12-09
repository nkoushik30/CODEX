import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {Solution s=new Solution();if(!Arrays.equals(s.dailyTemperatures(new int[]{73,74,75,71,69,72,76,73}),new int[]{1,1,4,2,1,1,0,0})||!Arrays.equals(s.dailyTemperatures(new int[]{1,1}),new int[]{0,0}))throw new AssertionError();System.out.println("Stack adapter 739 interface checks passed");}
}
