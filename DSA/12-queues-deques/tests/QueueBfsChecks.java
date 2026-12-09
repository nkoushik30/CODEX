import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

public final class QueueBfsChecks {
    private static int checks;
    private QueueBfsChecks() { }
    private static void check(boolean condition) { checks++; if (!condition) throw new AssertionError("check " + checks); }
    private static void rejects(Runnable action) { boolean failed = false; try { action.run(); } catch (IllegalArgumentException e) { failed = true; } check(failed); }
    public static void main(String[] args) {
        Random random = new Random(1202);
        for (int trial = 0; trial < 600; trial++) {
            int n = random.nextInt(12); List<List<Integer>> graph = new LinkedList<>(); int[][] paths = new int[n][n];
            for (int i = 0; i < n; i++) { Arrays.fill(paths[i], 1000); paths[i][i] = 0; List<Integer> row = new LinkedList<>();
                for (int j = 0; j < n; j++) if (random.nextInt(5) == 0) { row.add(j); if (random.nextBoolean()) row.add(j); paths[i][j] = Math.min(paths[i][j], 1); }
                graph.add(row);
            }
            for (int k = 0; k < n; k++) for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) paths[i][j] = Math.min(paths[i][j], paths[i][k] + paths[k][j]);
            List<Integer> sources = new ArrayList<>(); for (int i = 0; i < n; i++) if (random.nextBoolean()) { sources.add(i); if (random.nextBoolean()) sources.add(i); }
            int[] got = QueueBfs.distances(graph,sources);
            for (int v = 0; v < n; v++) { int best = 1000; for (int source : sources) best = Math.min(best,paths[source][v]); check(got[v] == (best == 1000 ? -1 : best)); }
        }
        for (int rows = 0; rows <= 6; rows++) for (int cols = 0; cols <= 6; cols++) for (int trial = 0; trial < 40; trial++) {
            int[][] binary = new int[rows][cols]; for (int[] row : binary) for (int c = 0; c < cols; c++) row[c] = random.nextInt(4) == 0 ? 0 : 1;
            int[][] saved = Arrays.stream(binary).map(int[]::clone).toArray(int[][]::new); int[][] got = QueueBfs.distancesToZeros(binary);
            for (int r = 0; r < rows; r++) for (int c = 0; c < cols; c++) {
                int best = 1000; for (int zr = 0; zr < rows; zr++) for (int zc = 0; zc < cols; zc++) if (binary[zr][zc] == 0) best = Math.min(best,Math.abs(r-zr)+Math.abs(c-zc));
                check(got[r][c] == (best == 1000 ? -1 : best));
            }
            check(Arrays.deepEquals(binary,saved));
        }
        rejects(() -> QueueBfs.distances(List.of(List.of(1)),List.of(0))); rejects(() -> QueueBfs.distances(List.of(List.of()),List.of(-1))); rejects(() -> QueueBfs.distancesToZeros(new int[][]{{1},{1,0}})); rejects(() -> QueueBfs.distancesToZeros(new int[][]{{2}}));
        check(QueueBfs.distances(List.of(List.of(2,1),List.of(3),List.of(4),List.of(4),List.of()),List.of(0))[4] == 2);
        int n = 20000; List<List<Integer>> chain = new ArrayList<>(); for (int i = 0; i < n; i++) chain.add(i + 1 < n ? List.of(i+1) : List.of()); check(QueueBfs.distances(chain,List.of(0))[n-1] == n-1);
        System.out.println("Unit graph BFS / Floyd distance / zero-grid Manhattan oracle checks passed: " + checks);
    }
}
