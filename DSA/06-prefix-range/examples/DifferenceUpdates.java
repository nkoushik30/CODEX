import java.math.BigInteger;

/** Offline half-open range updates; boundary edits are checked before any field changes. */
public final class DifferenceUpdates {
    private DifferenceUpdates() { }
    public static final class Array {
        private final long[] difference;
        public Array(int length) { if (length < 0) throw new IllegalArgumentException(); difference = new long[length]; }
        public void add(int left, int right, long delta) {
            java.util.Objects.checkFromToIndex(left, right, difference.length); if (left == right) return;
            long newLeft = Math.addExact(difference[left], delta);
            long newRight = right == difference.length ? 0 : Math.subtractExact(difference[right], delta);
            difference[left] = newLeft; if (right < difference.length) difference[right] = newRight;
        }
        public long[] materialize() {
            long[] values = new long[difference.length]; long running = 0;
            for (int i = 0; i < values.length; i++) values[i] = running = Math.addExact(running, difference[i]);
            return values;
        }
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
    public static void main(String[] args) {
        Array line = new Array(5); line.add(1, 4, 2); line.add(2, 5, -1);
        System.out.println(java.util.Arrays.toString(line.materialize()));
        Grid grid = new Grid(3, 4); grid.add(0, 1, 2, 3, 5); grid.add(1, 2, 3, 4, -2);
        for (long[] row : grid.materialize()) System.out.println(java.util.Arrays.toString(row));
    }
}
