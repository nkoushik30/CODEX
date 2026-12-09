import java.util.*;
class Solution {
    public int[][] updateMatrix(int[][] mat) {return distancesToZeros(mat);}
    private record Cell(int row,int column) { }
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
}
