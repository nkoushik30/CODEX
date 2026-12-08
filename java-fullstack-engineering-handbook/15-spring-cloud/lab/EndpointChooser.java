import java.util.List;

public final class EndpointChooser {
    private EndpointChooser() {}
    public static String choose(List<String> endpoints, int cursor) {
        if (endpoints == null || endpoints.isEmpty() || endpoints.stream().anyMatch(x -> x == null || x.isBlank())) {
            throw new IllegalArgumentException("healthy endpoints required");
        }
        return endpoints.get(Math.floorMod(cursor, endpoints.size()));
    }
}
