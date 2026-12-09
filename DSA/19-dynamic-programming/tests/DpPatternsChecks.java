import java.util.Random;

public final class DpPatternsChecks {
    private static int checks;
    private DpPatternsChecks() { }
    private static void equal(long actual,long expected){checks++;if(actual!=expected)throw new AssertionError(actual+" != "+expected);}
    private static long robberOracle(int[] values){
        long best=0;for(int mask=0;mask<(1<<values.length);mask++){
            if((mask&(mask<<1))!=0)continue;long total=0;
            for(int i=0;i<values.length;i++)if((mask&(1<<i))!=0)total+=values[i];best=Math.max(best,total);
        }return best;
    }
    private static long knapsackOracle(int[] w,int[] p,int capacity){
        long best=0;for(int mask=0;mask<(1<<w.length);mask++){
            int weight=0;long profit=0;for(int i=0;i<w.length;i++)if((mask&(1<<i))!=0){weight+=w[i];profit+=p[i];}
            if(weight<=capacity)best=Math.max(best,profit);
        }return best;
    }
    private static void checkRobber(int[] houses){
        long expected=robberOracle(houses);equal(DpPatterns.robberRecursive(houses),expected);equal(DpPatterns.robberMemoized(houses),expected);
        equal(DpPatterns.robberTable(houses),expected);equal(DpPatterns.robberConstantSpace(houses),expected);
    }
    private static void checkPack(int[] w,int[] p,int c){
        long expected=knapsackOracle(w,p,c);equal(DpPatterns.knapsackRecursive(w,p,c),expected);equal(DpPatterns.knapsackMemoized(w,p,c),expected);
        equal(DpPatterns.knapsackTable(w,p,c),expected);equal(DpPatterns.knapsackOneRow(w,p,c),expected);
    }
    public static void main(String[] args){
        checkRobber(new int[]{});checkRobber(new int[]{-3,-1});checkRobber(new int[]{Integer.MAX_VALUE,0,Integer.MAX_VALUE});
        checkPack(new int[]{2},new int[]{3},4);checkPack(new int[]{},new int[]{},0);checkPack(new int[]{1,1},new int[]{Integer.MAX_VALUE,Integer.MAX_VALUE},2);
        Random random=new Random(192021L);
        for(int trial=0;trial<500;trial++){
            int n=random.nextInt(11);int[] v=new int[n],w=new int[n],p=new int[n];
            for(int i=0;i<n;i++){v[i]=random.nextInt(51)-20;w[i]=1+random.nextInt(8);p[i]=random.nextInt(51)-20;}
            checkRobber(v);checkPack(w,p,random.nextInt(25));
        }
        System.out.println("DP assertions: "+checks+"; randomized paired cases: 500");
    }
}
