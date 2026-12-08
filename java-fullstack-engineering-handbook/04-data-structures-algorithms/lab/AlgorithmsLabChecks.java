package lab;

import java.util.List;
import java.util.Random;

public final class AlgorithmsLabChecks {
    private AlgorithmsLabChecks() {}
    public static void main(String[] args) {
        int[] input = {4, 1, 4, -2, 0};
        assert java.util.Arrays.equals(AlgorithmsLab.mergeSort(input), new int[]{-2, 0, 1, 4, 4});
        assert input[0] == 4;
        assert AlgorithmsLab.lowerBound(new int[]{1, 2, 2, 4}, 2) == 1;
        assert AlgorithmsLab.lowerBound(new int[]{1, 2}, 3) == 2;
        List<List<Integer>> graph = List.of(List.of(1, 2), List.of(3), List.of(), List.of());
        assert AlgorithmsLab.breadthFirst(graph, 0).equals(List.of(0, 1, 2, 3));
        Random random = new Random(123);
        for (int run = 0; run < 100; run++) {
            int[] data = random.ints(30, -50, 51).toArray();
            int[] expected = data.clone();
            java.util.Arrays.sort(expected);
            assert java.util.Arrays.equals(AlgorithmsLab.mergeSort(data), expected);
        }
        System.out.println("algorithm checks passed: 104");
    }
}
