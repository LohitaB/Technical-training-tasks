package parkinglot;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class ParkingLot {
    private final List<ParkingFloor> floors = new ArrayList<>();
    private final Map<String, Ticket> activeTickets = new HashMap<>();
    private final PricingStrategy pricing;

    public ParkingLot(PricingStrategy pricing) { this.pricing = pricing; }

    public void addFloor(ParkingFloor floor) { floors.add(floor); }

    /** Entry gate: find a spot, mark it taken, issue a ticket. Returns null if full. */
    public synchronized Ticket park(Vehicle v) {
        for (ParkingFloor floor : floors) {
            ParkingSpot spot = floor.findSpot(v);
            if (spot != null) {
                spot.park(v);
                Ticket t = new Ticket(UUID.randomUUID().toString().substring(0, 8),
                        v, spot, floor.getFloorNo(), LocalDateTime.now());
                activeTickets.put(t.getId(), t);
                return t;
            }
        }
        return null;
    }

    /** Exit gate: free the spot and return the fee. */
    public synchronized double unpark(String ticketId, LocalDateTime exitTime) {
        Ticket t = activeTickets.remove(ticketId);
        if (t == null) throw new IllegalArgumentException("Invalid ticket: " + ticketId);
        t.getSpot().free();
        return pricing.calculate(t, exitTime);
    }

    public long availableSpots() {
        return floors.stream().mapToLong(ParkingFloor::freeCount).sum();
    }
}
