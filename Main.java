package parkinglot;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot(new HourlyPricing());

        ParkingFloor f0 = new ParkingFloor(0);
        f0.addSpot(new ParkingSpot("0-B1", VehicleType.BIKE));
        f0.addSpot(new ParkingSpot("0-C1", VehicleType.CAR));
        f0.addSpot(new ParkingSpot("0-C2", VehicleType.CAR));
        f0.addSpot(new ParkingSpot("0-T1", VehicleType.TRUCK));
        lot.addFloor(f0);

        System.out.println("Free spots: " + lot.availableSpots());

        Ticket t1 = lot.park(new Vehicle("TN37-1234", VehicleType.CAR));
        Ticket t2 = lot.park(new Vehicle("TN37-9999", VehicleType.BIKE));
        System.out.println("Car  -> spot " + t1.getSpot().getId() + ", ticket " + t1.getId());
        System.out.println("Bike -> spot " + t2.getSpot().getId() + ", ticket " + t2.getId());
        System.out.println("Free spots: " + lot.availableSpots());

        // simulate 2h 30m stay -> billed 3 hours
        double fee = lot.unpark(t1.getId(), LocalDateTime.now().plusHours(2).plusMinutes(30));
        System.out.println("Car fee: Rs." + fee);
        System.out.println("Free spots: " + lot.availableSpots());
    }
}
