package lab;

import java.util.HashMap;
import java.util.Map;

public final class ParkingLot {
    public enum State { AVAILABLE, OCCUPIED }
    public record Spot(String id) {
        public Spot { if (id == null || id.isBlank()) throw new IllegalArgumentException("spot id required"); }
    }
    public record Ticket(String id, String spotId) {}
    private final Map<String, State> spots = new HashMap<>();
    private final Map<String, Ticket> active = new HashMap<>();
    private long sequence;

    public void addSpot(Spot spot) {
        if (spots.putIfAbsent(spot.id(), State.AVAILABLE) != null) throw new IllegalArgumentException("duplicate spot");
    }
    public Ticket park(String spotId) {
        if (spots.replace(spotId, State.AVAILABLE, State.OCCUPIED)) {
            Ticket ticket = new Ticket("t-" + (++sequence), spotId);
            active.put(ticket.id(), ticket);
            return ticket;
        }
        throw new IllegalStateException("spot unavailable");
    }
    public void exit(String ticketId) {
        Ticket ticket = active.remove(ticketId);
        if (ticket == null) throw new IllegalArgumentException("unknown or completed ticket");
        spots.put(ticket.spotId(), State.AVAILABLE);
    }
    public int availableCount() { return (int) spots.values().stream().filter(s -> s == State.AVAILABLE).count(); }
}
