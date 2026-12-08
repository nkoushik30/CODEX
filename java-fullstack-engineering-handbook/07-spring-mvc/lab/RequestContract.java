package lab;

import java.util.Set;

public final class RequestContract {
    private static final Set<String> ALLOWED_FIELDS = Set.of("displayName", "timezone");
    private RequestContract() {}
    public record Update(String displayName, String timezone) {}
    public static Update bind(String displayName, String timezone, Set<String> suppliedFields) {
        if (!ALLOWED_FIELDS.containsAll(suppliedFields)) throw new IllegalArgumentException("unknown writable field");
        if (displayName == null || displayName.isBlank()) throw new IllegalArgumentException("displayName required");
        if (timezone == null || timezone.isBlank()) throw new IllegalArgumentException("timezone required");
        return new Update(displayName.strip(), timezone.strip());
    }
    public static int statusFor(boolean found) { return found ? 200 : 404; }
}
