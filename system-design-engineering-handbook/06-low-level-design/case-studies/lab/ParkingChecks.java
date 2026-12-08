package lab;

public final class ParkingChecks {
    private ParkingChecks() {}
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot(); lot.addSpot(new ParkingLot.Spot("A1"));
        ParkingLot.Ticket ticket = lot.park("A1"); assert lot.availableCount() == 0;
        boolean full = false; try { lot.park("A1"); } catch (IllegalStateException expected) { full = true; }
        assert full; lot.exit(ticket.id()); assert lot.availableCount() == 1;
        boolean duplicateExit = false; try { lot.exit(ticket.id()); } catch (IllegalArgumentException expected) { duplicateExit = true; }
        assert duplicateExit; System.out.println("parking case checks passed: 4");
    }
}
