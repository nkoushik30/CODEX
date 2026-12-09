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
public void solveSudoku(char[][] board){if(!sudoku(board,JUDGE_LIMITS))throw new IllegalArgumentException("unsatisfiable board");}

    public static boolean sudoku(char[][] board,Limits limits){
        if(board.length!=9)throw new IllegalArgumentException("9x9 board required");for(char[] row:board)if(row.length!=9)throw new IllegalArgumentException("9x9 board required");int[] rows=new int[9],columns=new int[9],boxes=new int[9],empty=new int[81];int count=0;
        for(int r=0;r<9;r++)for(int c=0;c<9;c++){char value=board[r][c];if(value=='.'){empty[count++]=r*9+c;continue;}if(value<'1'||value>'9')throw new IllegalArgumentException("invalid digit");int bit=1<<(value-'1'),box=(r/3)*3+c/3;if(((rows[r]|columns[c]|boxes[box])&bit)!=0)throw new IllegalArgumentException("conflicting givens");rows[r]|=bit;columns[c]|=bit;boxes[box]|=bit;}
        if(count>limits.depth())throw new IllegalStateException("required depth exceeds limit");return sudoku(board,empty,count,0,rows,columns,boxes,new Guard(limits));
    }
    private static boolean sudoku(char[][] board,int[] empty,int count,int done,int[] rows,int[] columns,int[] boxes,Guard guard){
        guard.enter(done);if(done==count){guard.result();return true;}int best=done,bestCount=10;
        for(int i=done;i<count;i++){int r=empty[i]/9,c=empty[i]%9,box=(r/3)*3+c/3,available=(~(rows[r]|columns[c]|boxes[box]))&511,bits=Integer.bitCount(available);if(bits==0)return false;if(bits<bestCount){bestCount=bits;best=i;}}
        if(bestCount==0)return false;int swap=empty[done];empty[done]=empty[best];empty[best]=swap;int row=empty[done]/9,column=empty[done]%9,box=(row/3)*3+column/3,available=(~(rows[row]|columns[column]|boxes[box]))&511;
        try{while(available!=0){int bit=available&-available;available-=bit;rows[row]|=bit;columns[column]|=bit;boxes[box]|=bit;board[row][column]=(char)('1'+Integer.numberOfTrailingZeros(bit));boolean solved=false;try{solved=sudoku(board,empty,count,done+1,rows,columns,boxes,guard);if(solved)return true;}finally{if(!solved){board[row][column]='.';rows[row]&=~bit;columns[column]&=~bit;boxes[box]&=~bit;}}}return false;}finally{swap=empty[done];empty[done]=empty[best];empty[best]=swap;}
    }
}
