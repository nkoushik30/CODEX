package lab;

public final class BatchPlan {
    private BatchPlan() {}
    public static int batches(int rows, int batchSize) {
        if (rows < 0 || batchSize < 1) throw new IllegalArgumentException("invalid batch bounds");
        return rows == 0 ? 0 : 1 + (rows - 1) / batchSize;
    }
    public static int flushEvery(int processed, int batchSize) {
        if (processed < 0 || batchSize < 1) throw new IllegalArgumentException("invalid bounds");
        return processed > 0 && processed % batchSize == 0 ? 1 : 0;
    }
}
