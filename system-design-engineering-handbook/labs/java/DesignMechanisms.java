import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.HashSet;

/** Single-threaded, in-process teaching mechanisms with explicit inputs. */
public final class DesignMechanisms {
    private DesignMechanisms() {}

    public static final class TokenBucket {
        private final double capacity;
        private final double refillPerSecond;
        private double tokens;
        private long lastMillis;

        public TokenBucket(double capacity, double refillPerSecond, long startMillis) {
            if (!Double.isFinite(capacity) || !Double.isFinite(refillPerSecond) || capacity < 1 || refillPerSecond <= 0) {
                throw new IllegalArgumentException("invalid bucket settings");
            }
            this.capacity = capacity;
            this.refillPerSecond = refillPerSecond;
            tokens = capacity;
            lastMillis = startMillis;
        }

        public boolean accept(long nowMillis) {
            if (nowMillis < lastMillis) throw new IllegalArgumentException("time moved backward");
            double elapsed = Math.subtractExact(nowMillis, lastMillis) / 1000.0;
            tokens = Math.min(capacity, tokens + elapsed * refillPerSecond);
            lastMillis = nowMillis;
            if (tokens < 1) return false;
            tokens--;
            return true;
        }
    }

    public static final class TtlLru<K, V> {
        private final Map<K, Entry<V>> entries = new LinkedHashMap<>(16, 0.75f, true);
        private final int capacity;
        private final long ttlMillis;

        public TtlLru(int capacity, long ttlMillis) {
            if (capacity < 1 || ttlMillis < 1) throw new IllegalArgumentException("invalid limits");
            this.capacity = capacity;
            this.ttlMillis = ttlMillis;
        }

        public void put(K key, V value, long now) {
            entries.entrySet().removeIf(entry -> entry.getValue().expiresAt <= now);
            entries.put(key, new Entry<>(java.util.Objects.requireNonNull(value), Math.addExact(now, ttlMillis)));
            if (entries.size() > capacity) entries.remove(entries.keySet().iterator().next());
        }

        public Optional<V> get(K key, long now) {
            Entry<V> entry = entries.get(key);
            if (entry == null) return Optional.empty();
            if (now >= entry.expiresAt) {
                entries.remove(key);
                return Optional.empty();
            }
            return Optional.of(entry.value);
        }

        private record Entry<V>(V value, long expiresAt) {}
    }

    public static final class Inbox {
        private final Set<String> applied = new HashSet<>();
        private long total;

        public synchronized boolean credit(String id, long amount) {
            if (id == null || id.isBlank() || amount <= 0) throw new IllegalArgumentException("invalid credit");
            if (applied.contains(id)) return false;
            long updated = Math.addExact(total, amount);
            applied.add(id);
            total = updated;
            return true;
        }

        public synchronized long total() { return total; }
    }

    public static int quorum(int members) {
        if (members < 1) throw new IllegalArgumentException("invalid membership");
        return members / 2 + 1;
    }

    public static boolean overlaps(long startA, long endA, long startB, long endB) {
        if (startA >= endA || startB >= endB) throw new IllegalArgumentException("invalid interval");
        return startA < endB && startB < endA;
    }

    public static double backlog(double arrival, double service, double seconds) {
        if (!Double.isFinite(arrival) || !Double.isFinite(service) || !Double.isFinite(seconds)
                || arrival < 0 || service < 0 || seconds < 0) throw new IllegalArgumentException("invalid rates");
        return Math.max(0, arrival - service) * seconds;
    }
}
