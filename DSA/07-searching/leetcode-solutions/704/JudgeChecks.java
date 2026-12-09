import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {Solution s=new Solution();if(s.search(new int[]{-1,0,3,5,9,12},9)!=4 || s.search(new int[]{1},2)!=-1)throw new AssertionError();System.out.println("Search adapter 704 interface checks passed");}
}
