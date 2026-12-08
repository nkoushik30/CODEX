import java.util.List;
import java.util.Objects;

public final class DesignLabChecks {
    public static void main(String[] args) {
        var token = new DesignMechanisms.TokenBucket(5, 2, 0);
        for (int i = 0; i < 5; i++) equal(true, token.accept(0));
        equal(false, token.accept(0));
        equal(true, token.accept(500));
        equal(false, token.accept(500));
        System.out.println("PASS token capacity and refill");

        var cache = new DesignMechanisms.TtlLru<String,Integer>(2, 10);
        cache.put("a", 1, 0);
        cache.put("b", 2, 0);
        equal(1, cache.get("a", 1).orElseThrow());
        cache.put("c", 3, 2);
        equal(true, cache.get("b", 3).isEmpty());
        equal(true, cache.get("a", 10).isEmpty());
        equal(3, cache.get("c", 11).orElseThrow());
        System.out.println("PASS cache eviction and TTL boundary");

        var inbox = new DesignMechanisms.Inbox();
        equal(true, inbox.credit("m1", 7));
        equal(false, inbox.credit("m1", 7));
        equal(7L, inbox.total());
        System.out.println("PASS single business effect on local redelivery");

        equal(2, DesignMechanisms.quorum(3));
        equal(3, DesignMechanisms.quorum(5));
        equal(1000.0, DesignMechanisms.backlog(130, 80, 20));
        equal(false, DesignMechanisms.overlaps(1, 2, 2, 4));
        equal(true, DesignMechanisms.overlaps(2, 5, 1, 4));
        System.out.println("PASS quorum math, backlog and interval boundaries");

        var oldRing = new ConsistentHashRing(List.of("a", "b", "c"), 128);
        var newRing = new ConsistentHashRing(List.of("a", "b", "c", "d"), 128);
        var reordered = new ConsistentHashRing(List.of("c", "a", "b"), 128);
        int moved = 0;
        int removedMoved = 0;
        for (int i = 0; i < 20_000; i++) {
            String key = "sku-" + i;
            String oldOwner = oldRing.owner(key);
            String newOwner = newRing.owner(key);
            equal(oldOwner, reordered.owner(key));
            equal(3, oldRing.replicas(key, 3).stream().distinct().toList().size());
            if (!oldOwner.equals(newOwner)) { moved++; equal("d", newOwner); }
            if (newOwner.equals("d")) removedMoved++;
        }
        if (moved < 3_000 || moved > 7_000) throw new AssertionError("unexpected sampled remapping: " + moved);
        equal(moved, removedMoved);
        System.out.println("PASS consistent hashing addition, removal, distinct replicas and stable membership order");
        System.out.println("Observed deterministic fixture remaps: " + moved + "/20000");
    }

    private static void equal(Object expected, Object actual) {
        if (!Objects.equals(expected, actual)) throw new AssertionError("expected " + expected + ", got " + actual);
    }
}
