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
public boolean exist(char[][] board,String word){return wordExists(board,word,JUDGE_LIMITS);}
private static final int[] DR={1,0,0,-1},DC={0,-1,1,0};
    public static boolean wordExists(char[][] board,String word,Limits limits){
        int columns=board.length==0?0:board[0].length;for(char[] row:board)if(row.length!=columns)throw new IllegalArgumentException("ragged board");Guard guard=new Guard(limits);
        if(word.isEmpty()){guard.enter(0);guard.result();return true;}if(word.length()>limits.depth())throw new IllegalStateException("required depth exceeds limit");if((long)board.length*columns<word.length())return false;boolean[][] used=new boolean[board.length][columns];
        for(int r=0;r<board.length;r++)for(int c=0;c<columns;c++)if(board[r][c]==word.charAt(0)&&word(board,word,0,r,c,used,guard))return true;return false;
    }
    private static boolean word(char[][] board,String text,int at,int row,int column,boolean[][] used,Guard guard){
        guard.enter(at+1);if(at+1==text.length()){guard.result();return true;}used[row][column]=true;
        try{for(int d=0;d<4;d++){int r=row+DR[d],c=column+DC[d];if(r>=0&&r<board.length&&c>=0&&c<board[0].length&&!used[r][c]&&board[r][c]==text.charAt(at+1)&&word(board,text,at+1,r,c,used,guard))return true;}return false;}finally{used[row][column]=false;}
    }
}
