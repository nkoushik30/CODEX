package lab;

public final class Reservation {
    public enum State { HELD, CONFIRMED, CANCELLED }
    private final String id;
    private State state = State.HELD;
    public Reservation(String id) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id required");
        this.id = id;
    }
    public String id() { return id; }
    public State state() { return state; }
    public void confirm() {
        if (state != State.HELD) throw new IllegalStateException("only held reservation can be confirmed");
        state = State.CONFIRMED;
    }
    public void cancel() {
        if (state == State.CANCELLED) return;
        if (state == State.CONFIRMED) throw new IllegalStateException("confirmed reservation requires compensation");
        state = State.CANCELLED;
    }
}
