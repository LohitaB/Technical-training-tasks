package parkinglot;

import java.time.LocalDateTime;

/** Strategy pattern: swap pricing rules without touching ParkingLot. */
public interface PricingStrategy {
    double calculate(Ticket ticket, LocalDateTime exitTime);
}
