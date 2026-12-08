package lab;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public final class ConcurrencyLab {
    private ConcurrencyLab() {}

    public static int countTasks(int taskCount, int workers) throws InterruptedException {
        if (taskCount < 0 || workers < 1) throw new IllegalArgumentException("invalid task or worker count");
        AtomicInteger total = new AtomicInteger();
        ExecutorService executor = Executors.newFixedThreadPool(workers);
        try {
            for (int i = 0; i < taskCount; i++) executor.execute(total::incrementAndGet);
        } finally {
            executor.shutdown();
        }
        try {
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                executor.shutdownNow();
                throw new IllegalStateException("tasks did not finish before deadline");
            }
        } catch (InterruptedException interrupted) {
            executor.shutdownNow();
            throw interrupted;
        }
        return total.get();
    }
}
