import java.util.ArrayList;
import java.util.List;

/** Separate answers for state reconstruction and boundary variations. */
public final class DpExercises {
    private DpExercises() { }
    public static List<Integer> robberIndices(int[] values){
        long[] dp=new long[values.length+2];
        for(int i=values.length-1;i>=0;i--)dp[i]=Math.max(dp[i+1],(long)values[i]+dp[i+2]);
        List<Integer> indices=new ArrayList<>();
        for(int i=0;i<values.length;){
            if(dp[i+1]>=values[i]+dp[i+2])i++; // Deterministic tie: skip.
            else {indices.add(i);i+=2;}
        }
        return List.copyOf(indices);
    }
    private static long robRange(int[] values,int from,int to){
        long next=0,afterNext=0;
        for(int i=to-1;i>=from;i--){long current=Math.max(next,(long)values[i]+afterNext);afterNext=next;next=current;}
        return next;
    }
    public static long circularRobber(int[] values){
        if(values.length==0)return 0;
        if(values.length==1)return Math.max(0,values[0]);
        return Math.max(robRange(values,0,values.length-1),robRange(values,1,values.length));
    }
    public static List<Integer> knapsackIndices(int[] weights,int[] profits,int capacity){
        if(weights.length!=profits.length||capacity<0)throw new IllegalArgumentException();
        for(int weight:weights)if(weight<=0)throw new IllegalArgumentException();
        long[][] dp=new long[weights.length+1][capacity+1];
        for(int i=weights.length-1;i>=0;i--)for(int c=0;c<=capacity;c++){
            dp[i][c]=dp[i+1][c];
            if(weights[i]<=c)dp[i][c]=Math.max(dp[i][c],(long)profits[i]+dp[i+1][c-weights[i]]);
        }
        List<Integer> indices=new ArrayList<>();int remaining=capacity;
        for(int i=0;i<weights.length;i++){
            if(weights[i]<=remaining&&dp[i][remaining]>dp[i+1][remaining]){indices.add(i);remaining-=weights[i];}
        }
        return List.copyOf(indices);
    }
    public static boolean subsetSum(int[] weights,int target){
        if(target<0)throw new IllegalArgumentException();
        for(int weight:weights)if(weight<0)throw new IllegalArgumentException("nonnegative weights required");
        boolean[] reachable=new boolean[target+1];reachable[0]=true;
        for(int weight:weights)for(int sum=target;sum>=weight;sum--)reachable[sum]|=reachable[sum-weight];
        return reachable[target];
    }
    public static void main(String[] args){
        System.out.println(robberIndices(new int[]{2,7,9,3,1}));
        System.out.println(circularRobber(new int[]{2,3,2}));
        System.out.println(knapsackIndices(new int[]{2,3,4},new int[]{4,5,7},5));
        System.out.println(subsetSum(new int[]{2,3,4},5));
    }
}
