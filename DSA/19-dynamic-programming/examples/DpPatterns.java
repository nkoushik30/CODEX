import java.util.Arrays;

/** Exact fixed-width DP with no requirement that an item be selected. */
public final class DpPatterns {
    private DpPatterns() { }
    public static long robberRecursive(int[] values){return rob(values,0);}
    private static long rob(int[] values,int index){
        if(index>=values.length)return 0;
        return Math.max(rob(values,index+1),Math.addExact(values[index],rob(values,index+2)));
    }
    public static long robberMemoized(int[] values){
        long[] memo=new long[values.length];boolean[] seen=new boolean[values.length];
        return robMemo(values,0,memo,seen);
    }
    private static long robMemo(int[] values,int index,long[] memo,boolean[] seen){
        if(index>=values.length)return 0;if(seen[index])return memo[index];seen[index]=true;
        return memo[index]=Math.max(robMemo(values,index+1,memo,seen),Math.addExact(values[index],robMemo(values,index+2,memo,seen)));
    }
    public static long robberTable(int[] values){
        long[] dp=new long[values.length+2];
        for(int i=values.length-1;i>=0;i--)dp[i]=Math.max(dp[i+1],Math.addExact(values[i],dp[i+2]));
        return dp[0];
    }
    public static long robberConstantSpace(int[] values){
        long next=0,afterNext=0;
        for(int i=values.length-1;i>=0;i--){long current=Math.max(next,Math.addExact(values[i],afterNext));afterNext=next;next=current;}
        return next;
    }
    private static void validate(int[] weights,int[] profits,int capacity){
        if(weights.length!=profits.length||capacity<0)throw new IllegalArgumentException();
        for(int weight:weights)if(weight<=0)throw new IllegalArgumentException("positive weights required");
    }
    public static long knapsackRecursive(int[] weights,int[] profits,int capacity){
        validate(weights,profits,capacity);return pack(weights,profits,0,capacity);
    }
    private static long pack(int[] weights,int[] profits,int index,int capacity){
        if(index==weights.length)return 0;
        long best=pack(weights,profits,index+1,capacity);
        if(weights[index]<=capacity)best=Math.max(best,Math.addExact(profits[index],pack(weights,profits,index+1,capacity-weights[index])));
        return best;
    }
    public static long knapsackMemoized(int[] weights,int[] profits,int capacity){
        validate(weights,profits,capacity);long[][] memo=new long[weights.length][capacity+1];
        // Every optimum is >=0 (empty selection); -1 is safe as an uncomputed marker.
        for(long[] row:memo)Arrays.fill(row,-1);
        return packMemo(weights,profits,0,capacity,memo);
    }
    private static long packMemo(int[] weights,int[] profits,int index,int capacity,long[][] memo){
        if(index==weights.length)return 0;if(memo[index][capacity]>=0)return memo[index][capacity];
        long best=packMemo(weights,profits,index+1,capacity,memo);
        if(weights[index]<=capacity)best=Math.max(best,Math.addExact(profits[index],packMemo(weights,profits,index+1,capacity-weights[index],memo)));
        return memo[index][capacity]=best;
    }
    public static long knapsackTable(int[] weights,int[] profits,int capacity){
        validate(weights,profits,capacity);long[][] dp=new long[weights.length+1][capacity+1];
        for(int i=weights.length-1;i>=0;i--)for(int c=0;c<=capacity;c++){
            dp[i][c]=dp[i+1][c];
            if(weights[i]<=c)dp[i][c]=Math.max(dp[i][c],Math.addExact(profits[i],dp[i+1][c-weights[i]]));
        }
        return dp[0][capacity];
    }
    public static long knapsackOneRow(int[] weights,int[] profits,int capacity){
        validate(weights,profits,capacity);long[] dp=new long[capacity+1];
        for(int i=weights.length-1;i>=0;i--)for(int c=capacity;c>=weights[i];c--)
            dp[c]=Math.max(dp[c],Math.addExact(profits[i],dp[c-weights[i]]));
        return dp[capacity];
    }
    public static void main(String[] args){
        int[] houses={2,7,9,3,1};System.out.println(robberConstantSpace(houses));
        System.out.println(knapsackOneRow(new int[]{2,3,4},new int[]{4,5,7},5));
    }
}
