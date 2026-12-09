public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {Solution s=new Solution();int[][] d=s.updateMatrix(new int[][]{{0,0,0},{0,1,0},{1,1,1}});if(d[1][1]!=1||d[2][1]!=2||d[2][0]!=1)throw new AssertionError();if(s.updateMatrix(new int[][]{{1}})[0][0]!=-1)throw new AssertionError();System.out.println("Queue adapter 542 interface checks passed");}
}
