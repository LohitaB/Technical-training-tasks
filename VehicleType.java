package parkinglot;

/** Doubles as spot size. Order matters: BIKE < CAR < TRUCK. */
public enum VehicleType {
    BIKE(10), CAR(20), TRUCK(50);

    private final int hourlyRate;
    VehicleType(int hourlyRate) { this.hourlyRate = hourlyRate; }
    public int getHourlyRate() { return hourlyRate; }
}
