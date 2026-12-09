import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class GridConstraints {
    private GridConstraints() { }
    public static List<List<String>> queens(int n,BacktrackingGenerators.Limits limits){
        if(n<0)throw new IllegalArgumentException("negative n");if(n>limits.depth())throw new IllegalStateException("required depth exceeds limit");int diagonals=n==0?0:Math.toIntExact(2L*n-1);List<List<String>> output=new ArrayList<>();queens(0,new int[n],new boolean[n],new boolean[diagonals],new boolean[diagonals],output,new BacktrackingGenerators.Guard(limits));return List.copyOf(output);
    }
    private static void queens(int row,int[] positions,boolean[] columns,boolean[] down,boolean[] up,List<List<String>> output,BacktrackingGenerators.Guard guard){
        guard.enter(row);int n=positions.length;if(row==n){guard.result();List<String> board=new ArrayList<>(n);for(int column:positions){char[] line=new char[n];Arrays.fill(line,'.');line[column]='Q';board.add(new String(line));}output.add(List.copyOf(board));return;}
        for(int column=0;column<n;column++){int a=row-column+n-1,b=row+column;if(columns[column]||down[a]||up[b])continue;positions[row]=column;columns[column]=down[a]=up[b]=true;try{queens(row+1,positions,columns,down,up,output,guard);}finally{columns[column]=down[a]=up[b]=false;}}
    }
    /** Count-only variant: no solution boards are materialized; result-list limit is unused. */
    public static long countQueens(int n,BacktrackingGenerators.Limits limits){if(n<0)throw new IllegalArgumentException("negative n");if(n>limits.depth())throw new IllegalStateException("required depth exceeds limit");int diagonals=n==0?0:Math.toIntExact(2L*n-1);return countQueens(0,new boolean[n],new boolean[diagonals],new boolean[diagonals],new BacktrackingGenerators.Guard(limits));}
    private static long countQueens(int row,boolean[] columns,boolean[] down,boolean[] up,BacktrackingGenerators.Guard guard){guard.enter(row);int n=columns.length;if(row==n)return 1;long answer=0;for(int column=0;column<n;column++){int a=row-column+n-1,b=row+column;if(columns[column]||down[a]||up[b])continue;columns[column]=down[a]=up[b]=true;try{answer=Math.addExact(answer,countQueens(row+1,columns,down,up,guard));}finally{columns[column]=down[a]=up[b]=false;}}return answer;}
    private static int columns(int[][] grid){int columns=grid.length==0?0:grid[0].length;for(int[] row:grid){if(row.length!=columns)throw new IllegalArgumentException("ragged maze");for(int value:row)if(value!=0&&value!=1)throw new IllegalArgumentException("binary maze required");}return columns;}
    /** All simple open-cell paths from top-left to bottom-right, D/L/R/U choice order. */
    public static List<String> mazePaths(int[][] grid,BacktrackingGenerators.Limits limits){int columns=columns(grid);if(grid.length==0||columns==0||grid[0][0]==0||grid[grid.length-1][columns-1]==0)return List.of();List<String> output=new ArrayList<>();maze(grid,0,0,new boolean[grid.length][columns],new StringBuilder(),output,new BacktrackingGenerators.Guard(limits));return List.copyOf(output);}
    private static final int[] DR={1,0,0,-1},DC={0,-1,1,0};
    private static final char[] MOVE={'D','L','R','U'};
    private static void maze(int[][] grid,int row,int column,boolean[][] visited,StringBuilder path,List<String> output,BacktrackingGenerators.Guard guard){
        guard.enter(path.length());if(row==grid.length-1&&column==grid[0].length-1){guard.result();output.add(path.toString());return;}visited[row][column]=true;int length=path.length();
        try{for(int d=0;d<4;d++){int r=row+DR[d],c=column+DC[d];if(r<0||r>=grid.length||c<0||c>=grid[0].length||grid[r][c]==0||visited[r][c])continue;path.append(MOVE[d]);try{maze(grid,r,c,visited,path,output,guard);}finally{path.setLength(length);}}}finally{visited[row][column]=false;}
    }
    /** UTF-16 unit matching, four-neighbor moves, no cell reuse; never changes board. */
    public static boolean wordExists(char[][] board,String word,BacktrackingGenerators.Limits limits){
        int columns=board.length==0?0:board[0].length;for(char[] row:board)if(row.length!=columns)throw new IllegalArgumentException("ragged board");BacktrackingGenerators.Guard guard=new BacktrackingGenerators.Guard(limits);
        if(word.isEmpty()){guard.enter(0);guard.result();return true;}if(word.length()>limits.depth())throw new IllegalStateException("required depth exceeds limit");if((long)board.length*columns<word.length())return false;boolean[][] used=new boolean[board.length][columns];
        for(int r=0;r<board.length;r++)for(int c=0;c<columns;c++)if(board[r][c]==word.charAt(0)&&word(board,word,0,r,c,used,guard))return true;return false;
    }
    private static boolean word(char[][] board,String text,int at,int row,int column,boolean[][] used,BacktrackingGenerators.Guard guard){
        guard.enter(at+1);if(at+1==text.length()){guard.result();return true;}used[row][column]=true;
        try{for(int d=0;d<4;d++){int r=row+DR[d],c=column+DC[d];if(r>=0&&r<board.length&&c>=0&&c<board[0].length&&!used[r][c]&&board[r][c]==text.charAt(at+1)&&word(board,text,at+1,r,c,used,guard))return true;}return false;}finally{used[row][column]=false;}
    }
    /** 9x9 '.'/digit board; keep solved values only on true, restore on false or limit exception. */
    public static boolean sudoku(char[][] board,BacktrackingGenerators.Limits limits){
        if(board.length!=9)throw new IllegalArgumentException("9x9 board required");for(char[] row:board)if(row.length!=9)throw new IllegalArgumentException("9x9 board required");int[] rows=new int[9],columns=new int[9],boxes=new int[9],empty=new int[81];int count=0;
        for(int r=0;r<9;r++)for(int c=0;c<9;c++){char value=board[r][c];if(value=='.'){empty[count++]=r*9+c;continue;}if(value<'1'||value>'9')throw new IllegalArgumentException("invalid digit");int bit=1<<(value-'1'),box=(r/3)*3+c/3;if(((rows[r]|columns[c]|boxes[box])&bit)!=0)throw new IllegalArgumentException("conflicting givens");rows[r]|=bit;columns[c]|=bit;boxes[box]|=bit;}
        if(count>limits.depth())throw new IllegalStateException("required depth exceeds limit");return sudoku(board,empty,count,0,rows,columns,boxes,new BacktrackingGenerators.Guard(limits));
    }
    private static boolean sudoku(char[][] board,int[] empty,int count,int done,int[] rows,int[] columns,int[] boxes,BacktrackingGenerators.Guard guard){
        guard.enter(done);if(done==count){guard.result();return true;}int best=done,bestCount=10;
        for(int i=done;i<count;i++){int r=empty[i]/9,c=empty[i]%9,box=(r/3)*3+c/3,available=(~(rows[r]|columns[c]|boxes[box]))&511,bits=Integer.bitCount(available);if(bits==0)return false;if(bits<bestCount){bestCount=bits;best=i;}}
        if(bestCount==0)return false;int swap=empty[done];empty[done]=empty[best];empty[best]=swap;int row=empty[done]/9,column=empty[done]%9,box=(row/3)*3+column/3,available=(~(rows[row]|columns[column]|boxes[box]))&511;
        try{while(available!=0){int bit=available&-available;available-=bit;rows[row]|=bit;columns[column]|=bit;boxes[box]|=bit;board[row][column]=(char)('1'+Integer.numberOfTrailingZeros(bit));boolean solved=false;try{solved=sudoku(board,empty,count,done+1,rows,columns,boxes,guard);if(solved)return true;}finally{if(!solved){board[row][column]='.';rows[row]&=~bit;columns[column]&=~bit;boxes[box]&=~bit;}}}return false;}finally{swap=empty[done];empty[done]=empty[best];empty[best]=swap;}
    }
    public static void main(String[] args){BacktrackingGenerators.Limits limits=BacktrackingGenerators.Limits.standard();System.out.println(queens(4,limits));System.out.println(mazePaths(new int[][]{{1,1},{1,1}},limits));System.out.println(wordExists(new char[][]{{'A','B'},{'C','D'}},"ABD",limits));}
}
