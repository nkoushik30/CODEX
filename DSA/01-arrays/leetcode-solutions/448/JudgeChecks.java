import java.util.*;

public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        if(!new Solution().findDisappearedNumbers(new int[]{4,3,2,7,8,2,3,1}).equals(List.of(5,6)))throw new AssertionError();
        System.out.println("Judge wrapper 448: passed local interface check");
    }
}
