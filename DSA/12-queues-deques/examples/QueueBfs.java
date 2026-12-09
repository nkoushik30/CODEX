import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class QueueBfs {
    private QueueBfs() { }
    /** Unit-edge directed graph; duplicates/self loops allowed; absent=-1; deduplicated sources at distance0. */
    public static int[] distances(List<? extends List<Integer>> graph, Iterable<Integer> sources) {
        int n = graph.size(); List<List<Integer>> adjacency = new ArrayList<>(n);
        for (List<Integer> row : graph) {
            for (int vertex : row) if (vertex < 0 || vertex >= n) throw new IllegalArgumentException("invalid edge");
            adjacency.add(List.copyOf(row));
        }
        int[] distance = new int[n]; Arrays.fill(distance, -1); ArrayDeque<Integer> queue = new ArrayDeque<>();
        for (int source : sources) {
            if (source < 0 || source >= n) throw new IllegalArgumentException("invalid source");
            if (distance[source] < 0) { distance[source] = 0; queue.addLast(source); }
        }
        while (!queue.isEmpty()) {
            int vertex = queue.removeFirst();
            for (int next : adjacency.get(vertex)) if (distance[next] < 0) {
                distance[next] = Math.incrementExact(distance[vertex]); queue.addLast(next);
            }
        }
        return distance;
    }
    private record Cell(int row, int column) { }
    /** Four-neighbor Manhattan distance to nearest zero in a rectangular binary grid. No zero => -1. */
    public static int[][] distancesToZeros(int[][] binary) {
        int rows = binary.length, columns = rows == 0 ? 0 : binary[0].length;
        for (int[] row : binary) {
            if (row.length != columns) throw new IllegalArgumentException("ragged grid");
            for (int value : row) if (value != 0 && value != 1) throw new IllegalArgumentException("nonbinary grid");
        }
        int[][] distance = new int[rows][columns]; ArrayDeque<Cell> queue = new ArrayDeque<>();
        for (int r = 0; r < rows; r++) {
            Arrays.fill(distance[r], -1);
            for (int c = 0; c < columns; c++) if (binary[r][c] == 0) { distance[r][c] = 0; queue.addLast(new Cell(r, c)); }
        }
        int[] dr = {-1,1,0,0}, dc = {0,0,-1,1};
        while (!queue.isEmpty()) {
            Cell cell = queue.removeFirst();
            for (int d = 0; d < 4; d++) {
                int r = cell.row() + dr[d], c = cell.column() + dc[d];
                if (r >= 0 && r < rows && c >= 0 && c < columns && distance[r][c] < 0) {
                    distance[r][c] = Math.incrementExact(distance[cell.row()][cell.column()]); queue.addLast(new Cell(r,c));
                }
            }
        }
        return distance;
    }
    public static void main(String[] args) {
        System.out.println(Arrays.toString(distances(List.of(List.of(1,2),List.of(3),List.of(3),List.of(),List.of()),List.of(0))));
        System.out.println(Arrays.deepToString(distancesToZeros(new int[][]{{0,1,1},{1,1,0}})));
    }
}
