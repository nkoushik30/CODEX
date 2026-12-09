import java.util.*;
public final class Solution {
    public record Limits(long visited,int results,int depth) {
        public Limits {if(visited<=0||results<0||depth<0)throw new IllegalArgumentException("positive visited, nonnegative results/depth required");}
        public static Limits standard(){return new Limits(1_000_000,100_000,128);}
    }
    static final class Guard {
        private final Limits limits;
        private long visited;
        private int results;
        Guard(Limits limits){this.limits=limits;}
        void enter(int depth){if(depth>limits.depth()||visited==limits.visited())throw new IllegalStateException("search node/depth limit exceeded");visited++;}
        void result(){if(results==limits.results())throw new IllegalStateException("search result limit exceeded");results++;}
    }
    private static void depth(int needed,Limits limits){if(needed>limits.depth())throw new IllegalStateException("required depth exceeds limit");}
private static final Limits JUDGE_LIMITS=new Limits(Long.MAX_VALUE,Integer.MAX_VALUE,Integer.MAX_VALUE);
public List<List<Integer>> combinationSum3(int k,int n){return digitSums(k,n,JUDGE_LIMITS);}

    public static List<List<Integer>> digitSums(int k,long target,Limits limits){if(k<0||target<0)throw new IllegalArgumentException("nonnegative k/target");if(k>9)return List.of();depth(k,limits);List<List<Integer>> output=new ArrayList<>();digits(k,target,1,new ArrayList<>(),output,new Guard(limits));return List.copyOf(output);}
    private static void digits(int k,long remaining,int start,List<Integer> path,List<List<Integer>> output,Guard guard){
        guard.enter(path.size());int needed=k-path.size();if(needed==0){if(remaining==0){guard.result();output.add(List.copyOf(path));}return;}if(10-start<needed)return;int minimum=needed*(2*start+needed-1)/2,maximum=needed*(19-needed)/2;if(remaining<minimum||remaining>maximum)return;
        for(int value=start;value<=9;value++){path.add(value);try{digits(k,remaining-value,value+1,path,output,guard);}finally{path.remove(path.size()-1);}}
    }
}
