package lab;

public final class TransportModel {
    private TransportModel() {}
    public static String handshake() { return "SYN,SYN-ACK,ACK"; }
    public static int timeoutMillis(int attempt, int base, int cap) {
        if (attempt < 0 || base < 1 || cap < base) throw new IllegalArgumentException();
        return (int) Math.min((long) base << Math.min(attempt, 30), cap);
    }
    public static int inFlight(int congestionWindow, int receiveWindow) {
        if (congestionWindow < 0 || receiveWindow < 0) throw new IllegalArgumentException();
        return Math.min(congestionWindow, receiveWindow);
    }
    public static void main(String[] args) {
        System.out.println(handshake());
        System.out.println("inFlightBytes=" + inFlight(64_000, 48_000));
    }
}
