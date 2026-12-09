import java.util.List;
import java.util.Random;

public final class DpExercisesChecks {
    private static int checks;
    private DpExercisesChecks() { }
    private static void check(boolean ok){checks++;if(!ok)throw new AssertionError("DP exercise check "+checks);}
    private static long circularOracle(int[] values){
        long best=0;
        for(int mask=0;mask<(1<<values.length);mask++){
            if((mask&(mask<<1))!=0)continue;
            if(values.length>1&&(mask&1)!=0&&(mask&(1<<(values.length-1)))!=0)continue;
            long sum=0;for(int i=0;i<values.length;i++)if((mask&(1<<i))!=0)sum+=values[i];best=Math.max(best,sum);
        }return best;
    }
    public static void main(String[] args){
        check(DpExercises.robberIndices(new int[]{2,7,9,3,1}).equals(List.of(0,2,4)));
        check(DpExercises.circularRobber(new int[]{2,3,2})==3);check(DpExercises.circularRobber(new int[]{1})==1);
        check(DpExercises.circularRobber(new int[]{})==0);check(DpExercises.circularRobber(new int[]{-1})==0);
        check(DpExercises.knapsackIndices(new int[]{2,3,4},new int[]{4,5,7},5).equals(List.of(0,1)));
        check(DpExercises.subsetSum(new int[]{0,0},0));check(!DpExercises.subsetSum(new int[]{0,0},1));
        Random random=new Random(7262026L);
        for(int trial=0;trial<500;trial++){
            int n=random.nextInt(12),capacity=random.nextInt(25);int[] values=new int[n],weights=new int[n],profits=new int[n],subset=new int[n];
            for(int i=0;i<n;i++){values[i]=random.nextInt(40)-10;weights[i]=1+random.nextInt(8);profits[i]=random.nextInt(40)-10;subset[i]=random.nextInt(9);}
            List<Integer> robbed=DpExercises.robberIndices(values);long sum=0;int previous=-2;
            for(int i:robbed){check(i-previous>1);previous=i;sum+=values[i];}check(sum==DpPatterns.robberConstantSpace(values));
            check(DpExercises.circularRobber(values)==circularOracle(values));
            List<Integer> packed=DpExercises.knapsackIndices(weights,profits,capacity);int weight=0;long profit=0;previous=-1;
            for(int i:packed){check(i>previous);previous=i;weight+=weights[i];profit+=profits[i];}
            check(weight<=capacity);check(profit==DpPatterns.knapsackOneRow(weights,profits,capacity));
            boolean possible=false;
            for(int mask=0;mask<(1<<n);mask++){int total=0;for(int i=0;i<n;i++)if((mask&(1<<i))!=0)total+=subset[i];if(total==capacity)possible=true;}
            check(DpExercises.subsetSum(subset,capacity)==possible);
        }
        System.out.println("DP extension assertions: "+checks+"; generated cases: 500");
    }
}
