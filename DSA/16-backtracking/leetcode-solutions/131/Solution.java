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
public List<List<String>> partition(String s){return palindromePartitions(s,JUDGE_LIMITS);}

    public static List<List<String>> palindromePartitions(String text,Limits limits){depth(text.length(),limits);int n=text.length();boolean[][] palindrome=new boolean[n][n];for(int i=n-1;i>=0;i--)for(int j=i;j<n;j++)palindrome[i][j]=text.charAt(i)==text.charAt(j)&&(j-i<2||palindrome[i+1][j-1]);List<List<String>> output=new ArrayList<>();partitions(text,0,palindrome,new ArrayList<>(),output,new Guard(limits));return List.copyOf(output);}
    private static void partitions(String text,int start,boolean[][] palindrome,List<String> path,List<List<String>> output,Guard guard){
        guard.enter(path.size());if(start==text.length()){guard.result();output.add(List.copyOf(path));return;}for(int end=start;end<text.length();end++)if(palindrome[start][end]){path.add(text.substring(start,end+1));try{partitions(text,end+1,palindrome,path,output,guard);}finally{path.remove(path.size()-1);}}
    }
}
