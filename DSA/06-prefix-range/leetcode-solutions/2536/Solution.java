import java.math.BigInteger;
class Solution {
    public int[][] rangeAddQueries(int n,int[][] queries) {
        Grid updates=new Grid(n,n);for(int[] query:queries){if(query.length!=4)throw new IllegalArgumentException();updates.add(query[0],query[1],Math.addExact(query[2],1),Math.addExact(query[3],1),1);}
        long[][] values=updates.materialize();int[][] result=new int[n][n];for(int r=0;r<n;r++)for(int c=0;c<n;c++)result[r][c]=Math.toIntExact(values[r][c]);return result;
    }
    public static final class Grid {
        private final long[][] difference; private final int rows, columns;
        public Grid(int rows, int columns) {
            if (rows < 0 || columns < 0) throw new IllegalArgumentException(); this.rows = rows; this.columns = columns;
            difference = new long[rows][columns];
        }
        public void add(int top, int left, int bottom, int right, long delta) {
            java.util.Objects.checkFromToIndex(top, bottom, rows); java.util.Objects.checkFromToIndex(left, right, columns);
            if (top == bottom || left == right) return;
            int[] rs = {top, top, bottom, bottom}, cs = {left, right, left, right}; long[] next = new long[4];
            for (int i = 0; i < 4; i++) if (rs[i] < rows && cs[i] < columns)
                next[i] = i == 0 || i == 3 ? Math.addExact(difference[rs[i]][cs[i]], delta) : Math.subtractExact(difference[rs[i]][cs[i]], delta);
            for (int i = 0; i < 4; i++) if (rs[i] < rows && cs[i] < columns) difference[rs[i]][cs[i]] = next[i];
        }
        public long[][] materialize() {
            long[][] values = new long[rows][columns];
            for (int r = 0; r < rows; r++) for (int c = 0; c < columns; c++) {
                BigInteger value = BigInteger.valueOf(difference[r][c]);
                if (r > 0) value = value.add(BigInteger.valueOf(values[r - 1][c]));
                if (c > 0) value = value.add(BigInteger.valueOf(values[r][c - 1]));
                if (r > 0 && c > 0) value = value.subtract(BigInteger.valueOf(values[r - 1][c - 1]));
                values[r][c] = value.longValueExact();
            }
            return values;
        }
    }
}
