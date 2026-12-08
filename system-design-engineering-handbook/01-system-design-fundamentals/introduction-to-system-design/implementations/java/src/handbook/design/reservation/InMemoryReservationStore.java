package handbook.design.reservation;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import handbook.design.reservation.Reservation.Request;
import handbook.design.reservation.Reservation.Result;
import handbook.design.reservation.Reservation.Status;

/** Study adapter for one JVM. The monitor protects inventory and outcomes together. */
public final class InMemoryReservationStore implements ReservationStore {
    private final Map<String, Integer> inventory;
    private final Map<OperationKey, Recorded> operations = new HashMap<>();

    public InMemoryReservationStore(Map<String, Integer> startingInventory) {
        inventory = new HashMap<>(Map.copyOf(startingInventory));
        if (inventory.values().stream().anyMatch(value -> value < 0)) {
            throw new IllegalArgumentException("initial stock must be nonnegative");
        }
    }

    @Override
    public synchronized Result reserve(Request request) {
        Objects.requireNonNull(request, "request");
        OperationKey key = new OperationKey(request.clientId(), request.requestKey());
        Recorded prior = operations.get(key);
        if (prior != null) {
            return prior.request().equals(request) ? prior.result() : new Result(Status.KEY_CONFLICT);
        }

        Integer available = inventory.get(request.sku());
        Result result;
        if (available == null) {
            result = new Result(Status.UNKNOWN_ITEM);
        } else if (available < request.quantity()) {
            result = new Result(Status.UNAVAILABLE);
        } else {
            inventory.put(request.sku(), available - request.quantity());
            result = new Result(Status.RESERVED);
        }
        operations.put(key, new Recorded(request, result));
        return result;
    }

    synchronized int remaining(String sku) {
        Integer quantity = inventory.get(sku);
        if (quantity == null) {
            throw new IllegalArgumentException("unknown SKU");
        }
        return quantity;
    }

    private record OperationKey(String clientId, String requestKey) {
    }

    private record Recorded(Request request, Result result) {
    }
}
