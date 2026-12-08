package lab;

public final class Reservation {
    public enum Status { PENDING, CONFIRMED, CANCELLED }
    private final String id;
    private Status status = Status.PENDING;

    public Reservation(String id) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id must be non-empty");
        this.id = id;
    }

    public String id() { return id; }
    public synchronized Status status() { return status; }

    public synchronized void confirm() {
        if (status == Status.CONFIRMED) return;
        if (status != Status.PENDING) throw new IllegalStateException("cancelled reservation cannot be confirmed");
        status = Status.CONFIRMED;
    }

    public synchronized void cancel() {
        if (status == Status.CANCELLED) return;
        if (status != Status.PENDING) throw new IllegalStateException("confirmed reservation cannot be cancelled");
        status = Status.CANCELLED;
    }
}
