import java.math.BigInteger;
import java.util.Arrays;
import java.util.Random;

public final class DpBasicChecks {
    private static long checks;
    private static void check(boolean condition){checks++;if(!condition)throw new AssertionError("check "+checks);}
    private static BigInteger choose(int n,int k){BigInteger result=BigInteger.ONE;for(int i=1;i<=k;i++)result=result.multiply(BigInteger.valueOf(n-i+1)).divide(BigInteger.valueOf(i));return result;}
    /** Count ordered tilings by choosing which positions are double steps, not recurrence evaluation. */
    private static BigInteger tilings(int n){BigInteger sum=BigInteger.ZERO;for(int doubles=0;doubles<=n/2;doubles++)sum=sum.add(choose(n-doubles,doubles));return sum;}
    private static long frog(int[] heights,int k,int at){if(at==heights.length-1)return 0;long best=Long.MAX_VALUE;for(int next=at+1;next<heights.length&&next-at<=k;next++)best=Math.min(best,Math.abs((long)heights[next]-heights[at])+frog(heights,k,next));return best;}
    private static void invalid(Runnable action){boolean caught=false;try{action.run();}catch(IllegalArgumentException expected){caught=true;}check(caught);}
    public static void main(String[] args){for(int n=0;n<=300;n++){BigInteger expected=n==0?BigInteger.ZERO:tilings(n-1);check(DpBasics.fibonacciMemo(n).equals(expected));check(DpBasics.fibonacciTable(n).equals(expected));check(DpBasics.fibonacciRolling(n).equals(expected));check(DpBasics.stairs(n).equals(tilings(n)));if(n<=20)check(DpBasics.fibonacciRecursive(n).equals(expected));}check(DpBasics.fibonacciMemo(512).equals(tilings(511)));Random random=new Random(1901);for(int trial=0;trial<1000;trial++){int n=random.nextInt(11),k=1+random.nextInt(6);int[] heights=new int[n];for(int i=0;i<n;i++)heights[i]=random.nextInt(20)==0?(random.nextBoolean()?Integer.MIN_VALUE:Integer.MAX_VALUE):random.nextInt(101)-50;int[] saved=heights.clone();DpBasics.Frog answer=DpBasics.frog(heights,k);check(answer.energy()==(n==0?0:frog(heights,k,0)));check(Arrays.equals(heights,saved));if(n>0){check(answer.indices().get(0)==0&&answer.indices().get(answer.indices().size()-1)==n-1);long sum=0;for(int i=1;i<answer.indices().size();i++){int a=answer.indices().get(i-1),b=answer.indices().get(i);check(b>a&&b-a<=k);sum+=Math.abs((long)heights[b]-heights[a]);}check(sum==answer.energy());}else check(answer.indices().isEmpty());}check(DpBasics.frog(new int[]{Integer.MIN_VALUE,Integer.MAX_VALUE},1).energy()==4294967295L);invalid(()->DpBasics.fibonacciRecursive(36));invalid(()->DpBasics.fibonacciMemo(513));invalid(()->DpBasics.fibonacciRolling(-1));invalid(()->DpBasics.stairs(-1));invalid(()->DpBasics.frog(new int[]{},0));System.out.println("DP tiling-combination / exhaustive frog-route checks passed: "+checks);}
}
