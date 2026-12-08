package lab;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

public final class AlgorithmsLab {
    private AlgorithmsLab() {}

    public static int[] mergeSort(int[] values) {
        int[] result = values.clone();
        sort(result, new int[result.length], 0, result.length);
        return result;
    }

    private static void sort(int[] values, int[] scratch, int start, int end) {
        if (end - start < 2) return;
        int middle = start + (end - start) / 2;
        sort(values, scratch, start, middle);
        sort(values, scratch, middle, end);
        int left = start, right = middle, out = start;
        while (left < middle && right < end)
            scratch[out++] = values[left] <= values[right] ? values[left++] : values[right++];
        while (left < middle) scratch[out++] = values[left++];
        while (right < end) scratch[out++] = values[right++];
        System.arraycopy(scratch, start, values, start, end - start);
    }

    public static int lowerBound(int[] sorted, int target) {
        int low = 0, high = sorted.length;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (sorted[middle] < target) low = middle + 1;
            else high = middle;
        }
        return low;
    }

    public static List<Integer> breadthFirst(List<List<Integer>> graph, int start) {
        if (start < 0 || start >= graph.size()) throw new IllegalArgumentException("start outside graph");
        boolean[] visited = new boolean[graph.size()];
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        List<Integer> order = new ArrayList<>();
        visited[start] = true;
        queue.add(start);
        while (!queue.isEmpty()) {
            int node = queue.remove();
            order.add(node);
            for (int next : graph.get(node)) {
                if (next < 0 || next >= graph.size()) throw new IllegalArgumentException("neighbor outside graph");
                if (!visited[next]) { visited[next] = true; queue.add(next); }
            }
        }
        return List.copyOf(order);
    }
}
