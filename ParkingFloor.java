package parkinglot;

import java.util.ArrayList;
import java.util.List;

public class ParkingFloor {
    private final int floorNo;
    private final List<ParkingSpot> spots = new ArrayList<>();

    public ParkingFloor(int floorNo) { this.floorNo = floorNo; }

    public void addSpot(ParkingSpot spot) { spots.add(spot); }

    /** Returns the smallest free spot that fits (best fit), or null. */
    public ParkingSpot findSpot(Vehicle v) {
        ParkingSpot best = null;
        for (ParkingSpot s : spots) {
            if (s.canFit(v) && (best == null || s.getSize().compareTo(best.getSize()) < 0)) {
                best = s;
            }
        }
        return best;
    }

    public int getFloorNo() { return floorNo; }

    public long freeCount() { return spots.stream().filter(ParkingSpot::isFree).count(); }
}
