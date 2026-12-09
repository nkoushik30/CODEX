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
public List<String> generateParenthesis(int n){return parentheses(n,JUDGE_LIMITS);}

    public static List<String> parentheses(int pairs,Limits limits){if(pairs<0)throw new IllegalArgumentException("negative pairs");if(2L*pairs>limits.depth())throw new IllegalStateException("required depth exceeds limit");List<String> output=new ArrayList<>();parentheses(pairs,0,0,new StringBuilder(),output,new Guard(limits));return List.copyOf(output);}
    private static void parentheses(int pairs,int opens,int closes,StringBuilder path,List<String> output,Guard guard){
        guard.enter(path.length());if(closes==pairs){guard.result();output.add(path.toString());return;}int length=path.length();if(opens<pairs){path.append('(');try{parentheses(pairs,opens+1,closes,path,output,guard);}finally{path.setLength(length);}}if(closes<opens){path.append(')');try{parentheses(pairs,opens,closes+1,path,output,guard);}finally{path.setLength(length);}}
    }
}
