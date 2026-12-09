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
public List<List<Integer>> combinationSum2(int[] candidates,int target){return combinationSums(candidates,target,false,JUDGE_LIMITS);}

    public static List<List<Integer>> combinationSums(int[] candidates,long target,boolean reuse,Limits limits){
        if(target<0)throw new IllegalArgumentException("negative target");for(int value:candidates)if(value<=0)throw new IllegalArgumentException("positive candidates required");int[] source=candidates.clone();Arrays.sort(source);List<List<Integer>> output=new ArrayList<>();sums(source,0,target,reuse,new ArrayList<>(),output,new Guard(limits));return List.copyOf(output);
    }
    private static void sums(int[] values,int start,long remaining,boolean reuse,List<Integer> path,List<List<Integer>> output,Guard guard){
        guard.enter(path.size());if(remaining==0){guard.result();output.add(List.copyOf(path));return;}for(int i=start;i<values.length&&values[i]<=remaining;i++){if(i>start&&values[i]==values[i-1])continue;path.add(values[i]);try{sums(values,reuse?i:i+1,remaining-values[i],reuse,path,output,guard);}finally{path.remove(path.size()-1);}}
    }
}
