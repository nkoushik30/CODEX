import java.util.*;
public final class JudgeChecks {public static void main(String[] args){Solution s=new Solution();if(s.canCompleteCircuit(new int[]{1,2,3,4,5},new int[]{3,4,5,1,2})!=3||s.canCompleteCircuit(new int[]{1},new int[]{2})!=-1)throw new AssertionError();System.out.println("Greedy adapter 134 interface checks passed");}}
