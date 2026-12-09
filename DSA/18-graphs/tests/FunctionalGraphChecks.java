import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalInt;
import java.util.Random;

public final class FunctionalGraphChecks {
    private static long checks;
    private static void check(boolean condition){checks++;if(!condition)throw new AssertionError("check "+checks);}
    /** Follow until first repeated vertex; no indegree peeling or lifting. */
    private static void compare(int[] next){FunctionalGraph graph=new FunctionalGraph(next);int n=next.length;for(int from=0;from<n;from++){int[] first=new int[n];Arrays.fill(first,-1);List<Integer> path=new ArrayList<>();int v=from;while(first[v]<0){first[v]=path.size();path.add(v);v=next[v];}int tail=first[v],period=path.size()-tail;check(graph.distanceToCycle(from)==tail&&graph.cycleEntry(from)==v);for(long k:new long[]{0,1,2,3,n,2L*n,1_000_000_000L,Long.MAX_VALUE}){int at=k<path.size()?(int)k:tail+(int)((k-tail)%period);check(graph.kth(from,k)==path.get(at));}for(int to=0;to<n;to++)check(graph.forwardDistance(from,to).equals(first[to]<0?OptionalInt.empty():OptionalInt.of(first[to])));}} 
    private static void invalid(Runnable action){boolean caught=false;try{action.run();}catch(IllegalArgumentException expected){caught=true;}check(caught);}
    public static void main(String[] args){compare(new int[]{});for(int n=1;n<=5;n++){int total=1;for(int i=0;i<n;i++)total*=n;for(int code=0;code<total;code++){int[] next=new int[n];int bits=code;for(int i=0;i<n;i++){next[i]=bits%n;bits/=n;}compare(next);}}Random random=new Random(1804);for(int trial=0;trial<500;trial++){int n=1+random.nextInt(50);int[] next=new int[n];for(int i=0;i<n;i++)next[i]=random.nextInt(n);compare(next);}int[] next={1,1};FunctionalGraph graph=new FunctionalGraph(next);next[0]=0;check(graph.kth(0,1)==1);boolean frozen=false;try{graph.cycles().get(0).clear();}catch(UnsupportedOperationException expected){frozen=true;}check(frozen);int[] chain=new int[100000];for(int i=0;i<chain.length-1;i++)chain[i]=i+1;chain[chain.length-1]=chain.length-1;FunctionalGraph deep=new FunctionalGraph(chain);check(deep.distanceToCycle(0)==99999&&deep.kth(0,Long.MAX_VALUE)==99999);invalid(()->new FunctionalGraph(new int[]{1}));invalid(()->new FunctionalGraph(new int[]{-1}));invalid(()->graph.kth(0,-1));invalid(()->graph.kth(2,0));System.out.println("Functional graph first-repeat / forward-distance / large-jump checks passed: "+checks);}
}
