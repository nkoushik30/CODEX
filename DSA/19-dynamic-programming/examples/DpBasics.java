import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** Exact elementary recurrences, contrasting recursion/memo/table/rolling storage. */
public final class DpBasics {
    private DpBasics() { }
    public static BigInteger fibonacciRecursive(int n){if(n<0||n>35)throw new IllegalArgumentException("recursive teaching cap0..35");return recursive(n);}
    private static BigInteger recursive(int n){return n<2?BigInteger.valueOf(n):recursive(n-1).add(recursive(n-2));}
    public static BigInteger fibonacciMemo(int n){if(n<0||n>512)throw new IllegalArgumentException("recursive memo teaching cap0..512");BigInteger[] memo=new BigInteger[n+1];return memo(n,memo);}
    private static BigInteger memo(int n,BigInteger[] cache){if(cache[n]!=null)return cache[n];cache[n]=n<2?BigInteger.valueOf(n):memo(n-1,cache).add(memo(n-2,cache));return cache[n];}
    public static BigInteger fibonacciTable(int n){if(n<0)throw new IllegalArgumentException("nonnegative n");BigInteger[] table=new BigInteger[Math.addExact(n,1)];table[0]=BigInteger.ZERO;if(n>0)table[1]=BigInteger.ONE;for(int i=2;i<table.length;i++)table[i]=table[i-1].add(table[i-2]);return table[n];}
    public static BigInteger fibonacciRolling(int n){if(n<0)throw new IllegalArgumentException("nonnegative n");BigInteger a=BigInteger.ZERO,b=BigInteger.ONE;for(int i=0;i<n;i++){BigInteger next=a.add(b);a=b;b=next;}return a;}
    /** Number of ordered1/2-step climbs; zero steps has one empty climb. */
    public static BigInteger stairs(int steps){if(steps<0)throw new IllegalArgumentException("nonnegative steps");BigInteger previous=BigInteger.ONE,current=BigInteger.ONE;for(int i=0;i<steps;i++){BigInteger next=previous.add(current);previous=current;current=next;}return previous;}
    public record Frog(long energy,List<Integer> indices){public Frog {indices=List.copyOf(indices);}}
    /** Advance1..k positions, energy absolute height difference. Empty has zero/empty witness. */
    public static Frog frog(int[] heights,int k){if(k<=0)throw new IllegalArgumentException("positive k");if(heights.length==0)return new Frog(0,List.of());long[] cost=new long[heights.length];int[] parent=new int[heights.length];Arrays.fill(cost,Long.MAX_VALUE);cost[0]=0;parent[0]=0;for(int i=1;i<heights.length;i++)for(int jump=1;jump<=k&&jump<=i;jump++){int from=i-jump;long candidate=Math.addExact(cost[from],Math.abs((long)heights[i]-heights[from]));if(candidate<cost[i]){cost[i]=candidate;parent[i]=from;}}List<Integer> path=new ArrayList<>();for(int at=heights.length-1;;at=parent[at]){path.add(at);if(at==0)break;}Collections.reverse(path);return new Frog(cost[cost.length-1],path);}
    public static void main(String[] args){System.out.println(fibonacciMemo(10)+" "+fibonacciTable(10)+" "+fibonacciRolling(10));System.out.println(stairs(5));System.out.println(frog(new int[]{10,30,40,20},2));}
}
