import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {Solution s=new Solution();if(!Arrays.equals(s.asteroidCollision(new int[]{10,2,-5}),new int[]{10})||s.asteroidCollision(new int[]{8,-8}).length!=0||!Arrays.equals(s.asteroidCollision(new int[]{Integer.MAX_VALUE,Integer.MIN_VALUE}),new int[]{Integer.MIN_VALUE}))throw new AssertionError();System.out.println("Stack adapter 735 interface checks passed");}
}
