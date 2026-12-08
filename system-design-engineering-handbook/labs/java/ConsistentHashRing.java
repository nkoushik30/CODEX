import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.NavigableMap;
import java.util.TreeMap;

/** Educational ring. Membership is fixed for each instance. */
public final class ConsistentHashRing {
    private final NavigableMap<Long, String> tokens = new TreeMap<>();
    private final int nodeCount;

    public ConsistentHashRing(Collection<String> nodes, int virtualNodes) {
        if (nodes.isEmpty() || virtualNodes < 1 || new HashSet<>(nodes).size() != nodes.size()) {
            throw new IllegalArgumentException("expected unique nodes and a positive token count");
        }
        nodeCount = nodes.size();
        for (String node : nodes) {
            if (node == null || !node.matches("[A-Za-z0-9_-]+")) {
                throw new IllegalArgumentException("invalid node identifier");
            }
            for (int i = 0; i < virtualNodes; i++) {
                long position = hash("token:" + node + ":" + i);
                if (tokens.putIfAbsent(position, node) != null) {
                    throw new IllegalArgumentException("token collision");
                }
            }
        }
    }

    public String owner(String key) { return replicas(key, 1).getFirst(); }

    public List<String> replicas(String key, int count) {
        if (count < 1 || count > nodeCount) throw new IllegalArgumentException("invalid replica count");
        long p = hash("key:" + key);
        var result = new ArrayList<String>(count);
        var seen = new HashSet<String>();
        for (String node : tokens.tailMap(p, true).values()) {
            if (seen.add(node)) result.add(node);
            if (result.size() == count) return List.copyOf(result);
        }
        for (String node : tokens.headMap(p, false).values()) {
            if (seen.add(node)) result.add(node);
            if (result.size() == count) return List.copyOf(result);
        }
        throw new IllegalStateException("not enough distinct nodes");
    }

    private static long hash(String value) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(value.getBytes(StandardCharsets.UTF_8));
            return ByteBuffer.wrap(digest).getLong() & Long.MAX_VALUE;
        } catch (NoSuchAlgorithmException failure) {
            throw new IllegalStateException("JDK does not provide SHA-256", failure);
        }
    }
}
