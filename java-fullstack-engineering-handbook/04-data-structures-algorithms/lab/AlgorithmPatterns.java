package lab;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

/** Representative interview-pattern implementations with explicit input contracts. */
public final class AlgorithmPatterns {
    private AlgorithmPatterns() {}

    public static long[] prefixSums(int[] values) {
        long[] prefix = new long[values.length + 1];
        for (int i = 0; i < values.length; i++) prefix[i + 1] = prefix[i] + values[i];
        return prefix;
    }

    public static boolean hasPairWithSumSorted(int[] sorted, long target) {
        int left = 0, right = sorted.length - 1;
        while (left < right) {
            long sum = (long) sorted[left] + sorted[right];
            if (sum == target) return true;
            if (sum < target) left++; else right--;
        }
        return false;
    }

    public static long maxFixedWindowSum(int[] values, int width) {
        if (width <= 0 || width > values.length) throw new IllegalArgumentException("invalid window width");
        long sum = 0;
        for (int i = 0; i < width; i++) sum += values[i];
        long best = sum;
        for (int i = width; i < values.length; i++) {
            sum += (long) values[i] - values[i - width];
            best = Math.max(best, sum);
        }
        return best;
    }

    /** Each update is [inclusiveStart, exclusiveEnd, delta]. */
    public static long[] rangeAdd(int length, List<int[]> updates) {
        if (length < 0) throw new IllegalArgumentException("length must be non-negative");
        long[] delta = new long[length + 1];
        for (int[] update : updates) {
            if (update.length != 3 || update[0] < 0 || update[1] < update[0] || update[1] > length)
                throw new IllegalArgumentException("invalid half-open update");
            delta[update[0]] += update[2];
            if (update[1] < length) delta[update[1]] -= update[2];
        }
        long[] result = new long[length];
        long active = 0;
        for (int i = 0; i < length; i++) result[i] = active += delta[i];
        return result;
    }

    public static long minShippingCapacity(int[] weights, int days) {
        if (weights.length == 0 || days <= 0) throw new IllegalArgumentException("weights and days required");
        long low = 0, high = 0;
        for (int weight : weights) {
            if (weight < 0) throw new IllegalArgumentException("weights must be non-negative");
            low = Math.max(low, weight);
            high += weight;
        }
        while (low < high) {
            long capacity = low + (high - low) / 2;
            int usedDays = 1;
            long load = 0;
            for (int weight : weights) {
                if (load + weight > capacity) { usedDays++; load = 0; }
                load += weight;
            }
            if (usedDays <= days) high = capacity; else low = capacity + 1;
        }
        return low;
    }

    public static int[] nextGreaterIndices(int[] values) {
        int[] result = new int[values.length];
        Arrays.fill(result, -1);
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < values.length; i++) {
            while (!stack.isEmpty() && values[stack.peek()] < values[i]) result[stack.pop()] = i;
            stack.push(i);
        }
        return result;
    }

    public static List<Integer> topK(int[] values, int k) {
        if (k < 0 || k > values.length) throw new IllegalArgumentException("k outside input size");
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int value : values) {
            if (heap.size() < k) heap.add(value);
            else if (k > 0 && value > heap.peek()) { heap.remove(); heap.add(value); }
        }
        List<Integer> result = new ArrayList<>(heap);
        result.sort(Collections.reverseOrder());
        return List.copyOf(result);
    }

    public static int[][] mergeIntervals(int[][] intervals) {
        int[][] sorted = new int[intervals.length][2];
        for (int i = 0; i < intervals.length; i++) {
            if (intervals[i].length != 2 || intervals[i][0] > intervals[i][1]) throw new IllegalArgumentException("invalid interval");
            sorted[i] = intervals[i].clone();
        }
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> merged = new ArrayList<>();
        for (int[] interval : sorted) {
            if (merged.isEmpty() || merged.get(merged.size() - 1)[1] < interval[0]) merged.add(interval.clone());
            else merged.get(merged.size() - 1)[1] = Math.max(merged.get(merged.size() - 1)[1], interval[1]);
        }
        return merged.toArray(int[][]::new);
    }

    public static boolean canFinish(int courseCount, int[][] prerequisites) {
        if (courseCount < 0) throw new IllegalArgumentException("negative course count");
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < courseCount; i++) graph.add(new ArrayList<>());
        int[] incoming = new int[courseCount];
        for (int[] edge : prerequisites) {
            if (edge.length != 2 || edge[0] < 0 || edge[0] >= courseCount || edge[1] < 0 || edge[1] >= courseCount)
                throw new IllegalArgumentException("invalid prerequisite edge");
            graph.get(edge[1]).add(edge[0]);
            incoming[edge[0]]++;
        }
        ArrayDeque<Integer> ready = new ArrayDeque<>();
        for (int i = 0; i < courseCount; i++) if (incoming[i] == 0) ready.add(i);
        int visited = 0;
        while (!ready.isEmpty()) {
            int current = ready.remove();
            visited++;
            for (int next : graph.get(current)) if (--incoming[next] == 0) ready.add(next);
        }
        return visited == courseCount;
    }

    public record Edge(int to, long weight) {}

    public static List<Integer> depthFirst(List<List<Integer>> graph, int start) {
        if (start < 0 || start >= graph.size()) throw new IllegalArgumentException("start outside graph");
        boolean[] visited = new boolean[graph.size()];
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        List<Integer> order = new ArrayList<>();
        stack.push(start);
        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (visited[node]) continue;
            visited[node] = true;
            order.add(node);
            List<Integer> neighbors = graph.get(node);
            for (int i = neighbors.size() - 1; i >= 0; i--) {
                int next = neighbors.get(i);
                if (next < 0 || next >= graph.size()) throw new IllegalArgumentException("neighbor outside graph");
                if (!visited[next]) stack.push(next);
            }
        }
        return List.copyOf(order);
    }

    public static List<Integer> topologicalOrder(int nodeCount, int[][] edges) {
        if (!canFinish(nodeCount, edges)) throw new IllegalArgumentException("graph contains a cycle");
        List<List<Integer>> graph = new ArrayList<>();
        int[] incoming = new int[nodeCount];
        for (int i = 0; i < nodeCount; i++) graph.add(new ArrayList<>());
        for (int[] edge : edges) { graph.get(edge[0]).add(edge[1]); incoming[edge[1]]++; }
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < nodeCount; i++) if (incoming[i] == 0) queue.add(i);
        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.remove(); order.add(node);
            for (int next : graph.get(node)) if (--incoming[next] == 0) queue.add(next);
        }
        return List.copyOf(order);
    }

    public static long[] dijkstra(List<List<Edge>> graph, int source) {
        if (source < 0 || source >= graph.size()) throw new IllegalArgumentException("source outside graph");
        for (List<Edge> edges : graph) for (Edge edge : edges)
            if (edge.to < 0 || edge.to >= graph.size() || edge.weight < 0)
                throw new IllegalArgumentException("Dijkstra requires valid edges and non-negative weights");
        long[] distance = new long[graph.size()];
        Arrays.fill(distance, Long.MAX_VALUE);
        distance[source] = 0;
        PriorityQueue<long[]> queue = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        queue.add(new long[]{0, source});
        while (!queue.isEmpty()) {
            long[] current = queue.remove();
            long cost = current[0];
            int node = (int) current[1];
            if (cost != distance[node]) continue;
            for (Edge edge : graph.get(node)) {
                if (cost <= Long.MAX_VALUE - edge.weight && cost + edge.weight < distance[edge.to]) {
                    distance[edge.to] = cost + edge.weight;
                    queue.add(new long[]{distance[edge.to], edge.to});
                }
            }
        }
        return distance;
    }

    public static int lcsLength(String left, String right) {
        int[] previous = new int[right.length() + 1];
        for (int i = 1; i <= left.length(); i++) {
            int[] current = new int[right.length() + 1];
            for (int j = 1; j <= right.length(); j++)
                current[j] = left.charAt(i - 1) == right.charAt(j - 1) ? previous[j - 1] + 1 : Math.max(previous[j], current[j - 1]);
            previous = current;
        }
        return previous[right.length()];
    }

    public static int lisLength(int[] values) {
        int[] tails = new int[values.length];
        int size = 0;
        for (int value : values) {
            int low = 0, high = size;
            while (low < high) {
                int mid = low + (high - low) / 2;
                if (tails[mid] < value) low = mid + 1; else high = mid;
            }
            tails[low] = value;
            if (low == size) size++;
        }
        return size;
    }

    public static long houseRobber(int[] values) {
        long twoBack = 0, oneBack = 0;
        for (int value : values) {
            long current = Math.max(oneBack, twoBack + value);
            twoBack = oneBack;
            oneBack = current;
        }
        return oneBack;
    }

    public static int[] countBits(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be non-negative");
        int[] result = new int[n + 1];
        for (int i = 1; i <= n; i++) result[i] = result[i >>> 1] + (i & 1);
        return result;
    }

    public static int singleNumber(int[] values) {
        int result = 0;
        for (int value : values) result ^= value;
        return result;
    }

    public static int firstUniqueIndex(String text) {
        Map<Character, Integer> counts = new HashMap<>();
        for (int i = 0; i < text.length(); i++) counts.merge(text.charAt(i), 1, Integer::sum);
        for (int i = 0; i < text.length(); i++) if (counts.get(text.charAt(i)) == 1) return i;
        return -1;
    }

    public static long maxSubarraySum(int[] values) {
        if (values.length == 0) throw new IllegalArgumentException("nonempty input required");
        long ending = values[0], best = ending;
        for (int i = 1; i < values.length; i++) {
            ending = Math.max(values[i], ending + values[i]);
            best = Math.max(best, ending);
        }
        return best;
    }

    public static boolean validParentheses(String text) {
        ArrayDeque<Character> stack = new ArrayDeque<>();
        for (char ch : text.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') stack.push(ch);
            else if (ch == ')' || ch == ']' || ch == '}') {
                if (stack.isEmpty()) return false;
                char open = stack.pop();
                if ((ch == ')' && open != '(') || (ch == ']' && open != '[') || (ch == '}' && open != '{')) return false;
            } else return false;
        }
        return stack.isEmpty();
    }

    public static int coinChange(int[] coins, int amount) {
        if (amount < 0) throw new IllegalArgumentException("negative amount");
        int[] best = new int[amount + 1];
        Arrays.fill(best, amount + 1);
        best[0] = 0;
        for (int coin : coins) {
            if (coin <= 0) throw new IllegalArgumentException("coins must be positive");
            for (int total = coin; total <= amount; total++) best[total] = Math.min(best[total], best[total - coin] + 1);
        }
        return best[amount] > amount ? -1 : best[amount];
    }

    public static long knapsack01(int[] weights, int[] values, int capacity) {
        if (weights.length != values.length || capacity < 0) throw new IllegalArgumentException("invalid knapsack input");
        long[] best = new long[capacity + 1];
        for (int item = 0; item < weights.length; item++) {
            if (weights[item] < 0) throw new IllegalArgumentException("negative item weight");
            for (int space = capacity; space >= weights[item]; space--)
                best[space] = Math.max(best[space], best[space - weights[item]] + values[item]);
        }
        return best[capacity];
    }

    public static List<List<Integer>> subsets(int[] values) {
        List<List<Integer>> result = new ArrayList<>();
        subsets(values, 0, new ArrayList<>(), result);
        return List.copyOf(result);
    }

    public static long countNQueensSolutions(int n) {
        if (n < 0 || n > 15) throw new IllegalArgumentException("n must be within [0,15]");
        long mask = (1L << n) - 1;
        return placeQueens(mask, 0, 0, 0);
    }

    private static long placeQueens(long mask, long columns, long descending, long ascending) {
        if (columns == mask) return 1;
        long available = mask & ~(columns | descending | ascending);
        long count = 0;
        while (available != 0) {
            long bit = available & -available;
            available -= bit;
            count += placeQueens(mask, columns | bit, (descending | bit) << 1 & mask, (ascending | bit) >>> 1);
        }
        return count;
    }

    private static void subsets(int[] values, int index, List<Integer> chosen, List<List<Integer>> result) {
        if (index == values.length) { result.add(List.copyOf(chosen)); return; }
        subsets(values, index + 1, chosen, result);
        chosen.add(values[index]);
        subsets(values, index + 1, chosen, result);
        chosen.remove(chosen.size() - 1);
    }

    public static boolean hasCycle(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    public static ListNode reverseList(ListNode head) {
        ListNode previous = null, current = head;
        while (current != null) {
            ListNode next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        return previous;
    }

    /** Returns the second middle node when the list length is even. */
    public static ListNode middleNode(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
        return slow;
    }

    public static final class ListNode {
        public final int value;
        public ListNode next;
        public ListNode(int value) { this.value = value; }
    }

    public static final class TreeNode {
        public final int value;
        public TreeNode left;
        public TreeNode right;
        public TreeNode(int value) { this.value = value; }
    }

    public static List<Integer> inorder(TreeNode root) {
        List<Integer> values = new ArrayList<>();
        ArrayDeque<TreeNode> stack = new ArrayDeque<>();
        TreeNode current = root;
        while (current != null || !stack.isEmpty()) {
            while (current != null) { stack.push(current); current = current.left; }
            current = stack.pop();
            values.add(current.value);
            current = current.right;
        }
        return List.copyOf(values);
    }

    public static boolean containsBst(TreeNode root, int target) {
        TreeNode current = root;
        while (current != null) {
            if (target == current.value) return true;
            current = target < current.value ? current.left : current.right;
        }
        return false;
    }

    public static List<List<Integer>> levelOrder(TreeNode root) {
        if (root == null) return List.of();
        ArrayDeque<TreeNode> queue = new ArrayDeque<>();
        List<List<Integer>> levels = new ArrayList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> level = new ArrayList<>(levelSize);
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.remove();
                level.add(node.value);
                if (node.left != null) queue.add(node.left);
                if (node.right != null) queue.add(node.right);
            }
            levels.add(List.copyOf(level));
        }
        return List.copyOf(levels);
    }

    public static final class Trie {
        private final Trie[] children = new Trie[26];
        private boolean terminal;
        public void insert(String word) {
            Trie node = this;
            for (char ch : word.toCharArray()) node = node.children[index(ch)] == null ? (node.children[index(ch)] = new Trie()) : node.children[index(ch)];
            node.terminal = true;
        }
        public boolean search(String word) { Trie node = find(word); return node != null && node.terminal; }
        public boolean startsWith(String prefix) { return find(prefix) != null; }
        private Trie find(String text) {
            Trie node = this;
            for (char ch : text.toCharArray()) { node = node.children[index(ch)]; if (node == null) return null; }
            return node;
        }
        private static int index(char ch) {
            if (ch < 'a' || ch > 'z') throw new IllegalArgumentException("trie supports lowercase ASCII letters");
            return ch - 'a';
        }
    }

    public static final class FenwickTree {
        private final long[] tree;
        public FenwickTree(int size) {
            if (size < 0) throw new IllegalArgumentException("negative size");
            tree = new long[size + 1];
        }
        public void add(int zeroBasedIndex, long delta) {
            if (zeroBasedIndex < 0 || zeroBasedIndex >= tree.length - 1) throw new IllegalArgumentException("index outside tree");
            for (int i = zeroBasedIndex + 1; i < tree.length; i += i & -i) tree[i] += delta;
        }
        public long prefixSum(int exclusiveEnd) {
            if (exclusiveEnd < 0 || exclusiveEnd >= tree.length) throw new IllegalArgumentException("prefix outside tree");
            long total = 0;
            for (int i = exclusiveEnd; i > 0; i -= i & -i) total += tree[i];
            return total;
        }
        public long rangeSum(int start, int end) {
            if (start < 0 || end < start || end >= tree.length) throw new IllegalArgumentException("invalid range");
            return prefixSum(end) - prefixSum(start);
        }
    }

    public static final class DisjointSet {
        private final int[] parent;
        private final int[] size;
        public DisjointSet(int count) {
            if (count < 0) throw new IllegalArgumentException("negative count");
            parent = new int[count]; size = new int[count];
            for (int i = 0; i < count; i++) { parent[i] = i; size[i] = 1; }
        }
        public int find(int value) {
            if (value < 0 || value >= parent.length) throw new IllegalArgumentException("value outside set");
            while (value != parent[value]) { parent[value] = parent[parent[value]]; value = parent[value]; }
            return value;
        }
        public boolean union(int left, int right) {
            int a = find(left), b = find(right);
            if (a == b) return false;
            if (size[a] < size[b]) { int temp = a; a = b; b = temp; }
            parent[b] = a; size[a] += size[b];
            return true;
        }
    }

    public static final class SegmentTree {
        private final int size;
        private final long[] tree;
        public SegmentTree(int[] values) {
            size = values.length;
            tree = new long[Math.max(1, size * 4)];
            if (size > 0) build(values, 1, 0, size);
        }
        private void build(int[] values, int node, int left, int right) {
            if (right - left == 1) { tree[node] = values[left]; return; }
            int mid = left + (right - left) / 2;
            build(values, node * 2, left, mid); build(values, node * 2 + 1, mid, right);
            tree[node] = tree[node * 2] + tree[node * 2 + 1];
        }
        public void set(int index, long value) { checkIndex(index); set(1, 0, size, index, value); }
        private void set(int node, int left, int right, int index, long value) {
            if (right - left == 1) { tree[node] = value; return; }
            int mid = left + (right - left) / 2;
            if (index < mid) set(node * 2, left, mid, index, value); else set(node * 2 + 1, mid, right, index, value);
            tree[node] = tree[node * 2] + tree[node * 2 + 1];
        }
        public long sum(int from, int to) {
            if (from < 0 || to < from || to > size) throw new IllegalArgumentException("invalid half-open range");
            return from == to ? 0 : sum(1, 0, size, from, to);
        }
        private long sum(int node, int left, int right, int from, int to) {
            if (from <= left && right <= to) return tree[node];
            int mid = left + (right - left) / 2;
            long result = 0;
            if (from < mid) result += sum(node * 2, left, mid, from, to);
            if (to > mid) result += sum(node * 2 + 1, mid, right, from, to);
            return result;
        }
        private void checkIndex(int index) {
            if (index < 0 || index >= size) throw new IllegalArgumentException("index outside tree");
        }
    }
}
