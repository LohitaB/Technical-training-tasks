package parkinglot;

import java.time.LocalDateTime;

public class Ticket {
    private final String id;
    private final Vehicle vehicle;
    private final ParkingSpot spot;
    private final int floorNo;
    private final LocalDateTime entryTime;

    public Ticket(String id, Vehicle vehicle, ParkingSpot spot, int floorNo, LocalDateTime entryTime) {
        this.id = id;
        this.vehicle = vehicle;
        this.spot = spot;
        this.floorNo = floorNo;
        this.entryTime = entryTime;
    }

    public String getId() { return id; }
    public Vehicle getVehicle() { return vehicle; }
    public ParkingSpot getSpot() { return spot; }
    public int getFloorNo() { return floorNo; }
    public LocalDateTime getEntryTime() { return entryTime; }
}
