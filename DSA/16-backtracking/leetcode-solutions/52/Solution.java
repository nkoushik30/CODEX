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
public int totalNQueens(int n){return Math.toIntExact(countQueens(n,JUDGE_LIMITS));}

    public static long countQueens(int n,Limits limits){if(n<0)throw new IllegalArgumentException("negative n");if(n>limits.depth())throw new IllegalStateException("required depth exceeds limit");int diagonals=n==0?0:Math.toIntExact(2L*n-1);return countQueens(0,new boolean[n],new boolean[diagonals],new boolean[diagonals],new Guard(limits));}
    private static long countQueens(int row,boolean[] columns,boolean[] down,boolean[] up,Guard guard){guard.enter(row);int n=columns.length;if(row==n)return 1;long answer=0;for(int column=0;column<n;column++){int a=row-column+n-1,b=row+column;if(columns[column]||down[a]||up[b])continue;columns[column]=down[a]=up[b]=true;try{answer=Math.addExact(answer,countQueens(row+1,columns,down,up,guard));}finally{columns[column]=down[a]=up[b]=false;}}return answer;}
}
