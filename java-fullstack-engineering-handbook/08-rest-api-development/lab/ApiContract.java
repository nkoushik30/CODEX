package lab;

import java.util.Objects;

public final class ApiContract {
    private ApiContract() {}
    public record PageRequest(int limit, String cursor) {}
    public static String resourceId(String raw) {
        if (raw == null || !raw.matches("[A-Za-z0-9_-]{1,64}")) throw new IllegalArgumentException("invalid resource id");
        return raw;
    }
    public static PageRequest page(int limit, String cursor) {
        if (limit < 1 || limit > 100) throw new IllegalArgumentException("limit outside 1..100");
        if (cursor != null && cursor.length() > 256) throw new IllegalArgumentException("cursor too long");
        return new PageRequest(limit, cursor);
    }
    public static String idempotencyKey(String key) {
        Objects.requireNonNull(key);
        if (!key.matches("[A-Za-z0-9_-]{16,128}")) throw new IllegalArgumentException("invalid idempotency key");
        return key;
    }
}
