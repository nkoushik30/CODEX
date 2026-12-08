package lab;

import java.util.HashMap;
import java.util.Map;

public final class OrderService {
    public record Request(String id, int totalCents) {}
    public record Result(boolean accepted, String reason) {}
    private final Map<String, Request> repository = new HashMap<>();

    public Result place(Request request) {
        if (request == null || request.id() == null || request.id().isBlank() || request.totalCents() <= 0)
            return new Result(false, "invalid");
        if (repository.containsKey(request.id())) return new Result(false, "duplicate");
        repository.put(request.id(), request);
        return new Result(true, "created");
    }

    public int size() { return repository.size(); }
}
