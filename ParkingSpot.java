package parkinglot;

public class ParkingSpot {
    private final String id;
    private final VehicleType size;
    private Vehicle vehicle;

    public ParkingSpot(String id, VehicleType size) {
        this.id = id;
        this.size = size;
    }

    public boolean isFree() { return vehicle == null; }

    /** A vehicle fits a spot of the same or bigger size. */
    public boolean canFit(Vehicle v) {
        return isFree() && size.compareTo(v.getType()) >= 0;
    }

    public void park(Vehicle v) { this.vehicle = v; }
    public void free() { this.vehicle = null; }

    public String getId() { return id; }
    public VehicleType getSize() { return size; }
}
