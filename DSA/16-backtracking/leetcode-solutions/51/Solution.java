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
public List<List<String>> solveNQueens(int n){return queens(n,JUDGE_LIMITS);}

    public static List<List<String>> queens(int n,Limits limits){
        if(n<0)throw new IllegalArgumentException("negative n");if(n>limits.depth())throw new IllegalStateException("required depth exceeds limit");int diagonals=n==0?0:Math.toIntExact(2L*n-1);List<List<String>> output=new ArrayList<>();queens(0,new int[n],new boolean[n],new boolean[diagonals],new boolean[diagonals],output,new Guard(limits));return List.copyOf(output);
    }
    private static void queens(int row,int[] positions,boolean[] columns,boolean[] down,boolean[] up,List<List<String>> output,Guard guard){
        guard.enter(row);int n=positions.length;if(row==n){guard.result();List<String> board=new ArrayList<>(n);for(int column:positions){char[] line=new char[n];Arrays.fill(line,'.');line[column]='Q';board.add(new String(line));}output.add(List.copyOf(board));return;}
        for(int column=0;column<n;column++){int a=row-column+n-1,b=row+column;if(columns[column]||down[a]||up[b])continue;positions[row]=column;columns[column]=down[a]=up[b]=true;try{queens(row+1,positions,columns,down,up,output,guard);}finally{columns[column]=down[a]=up[b]=false;}}
    }
}
