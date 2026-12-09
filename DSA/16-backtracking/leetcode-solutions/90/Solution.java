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
public List<List<Integer>> subsetsWithDup(int[] nums){return subsets(nums,true,JUDGE_LIMITS);}

    public static List<List<Integer>> subsets(int[] values,boolean unique,Limits limits){
        depth(values.length,limits);int[] source=values.clone();if(unique)Arrays.sort(source);List<List<Integer>> output=new ArrayList<>();Guard guard=new Guard(limits);
        if(unique)uniqueSubsets(source,0,new ArrayList<>(),output,guard);else positionalSubsets(source,0,new ArrayList<>(),output,guard);return List.copyOf(output);
    }
    private static void positionalSubsets(int[] values,int at,List<Integer> path,List<List<Integer>> output,Guard guard){
        guard.enter(at);if(at==values.length){guard.result();output.add(List.copyOf(path));return;}positionalSubsets(values,at+1,path,output,guard);path.add(values[at]);try{positionalSubsets(values,at+1,path,output,guard);}finally{path.remove(path.size()-1);}
    }
    private static void uniqueSubsets(int[] values,int start,List<Integer> path,List<List<Integer>> output,Guard guard){
        guard.enter(path.size());guard.result();output.add(List.copyOf(path));for(int i=start;i<values.length;i++){if(i>start&&values[i]==values[i-1])continue;path.add(values[i]);try{uniqueSubsets(values,i+1,path,output,guard);}finally{path.remove(path.size()-1);}}
    }
}
