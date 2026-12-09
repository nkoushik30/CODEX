import java.util.*;

public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        NumMatrix matrix=new NumMatrix(new int[][]{{1,2},{3,4}});if(matrix.sumRegion(1,0,1,1)!=7||matrix.sumRegion(0,1,1,1)!=6)throw new AssertionError();
        System.out.println("Judge wrapper 304: passed local interface check");
    }
}
