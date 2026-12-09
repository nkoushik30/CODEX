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
public List<List<Integer>> permuteUnique(int[] nums){return permutations(nums,true,JUDGE_LIMITS);}

    public static List<List<Integer>> permutations(int[] values,boolean unique,Limits limits){depth(values.length,limits);int[] source=values.clone();if(unique)Arrays.sort(source);List<List<Integer>> output=new ArrayList<>();permutations(source,new boolean[source.length],unique,new ArrayList<>(),output,new Guard(limits));return List.copyOf(output);}
    private static void permutations(int[] values,boolean[] used,boolean unique,List<Integer> path,List<List<Integer>> output,Guard guard){
        guard.enter(path.size());if(path.size()==values.length){guard.result();output.add(List.copyOf(path));return;}
        for(int i=0;i<values.length;i++){if(used[i]||unique&&i>0&&values[i]==values[i-1]&&!used[i-1])continue;used[i]=true;path.add(values[i]);try{permutations(values,used,unique,path,output,guard);}finally{path.remove(path.size()-1);used[i]=false;}}
    }
}
