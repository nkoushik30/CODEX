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
public List<List<Integer>> combine(int n,int k){return combinations(n,k,JUDGE_LIMITS);}

    public static List<List<Integer>> combinations(int n,int k,Limits limits){if(n<0||k<0)throw new IllegalArgumentException("nonnegative n/k");if(k>n)return List.of();depth(k,limits);List<List<Integer>> output=new ArrayList<>();combinations(n,k,1,new ArrayList<>(),output,new Guard(limits));return List.copyOf(output);}
    private static void combinations(int n,int k,long start,List<Integer> path,List<List<Integer>> output,Guard guard){
        guard.enter(path.size());int needed=k-path.size();if(needed==0){guard.result();output.add(List.copyOf(path));return;}long last=(long)n-needed+1;
        for(long value=start;value<=last;value++){path.add((int)value);try{combinations(n,k,value+1,path,output,guard);}finally{path.remove(path.size()-1);}}
    }
}
