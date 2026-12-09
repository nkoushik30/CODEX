import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {Solution s=new Solution();int[] a={1,2,1,3,5,6,4};int i=s.findPeakElement(a);if(i<0 || i>0&&a[i]<=a[i-1] || i+1<a.length&&a[i]<=a[i+1])throw new AssertionError();System.out.println("Search adapter 162 interface checks passed");}
}
