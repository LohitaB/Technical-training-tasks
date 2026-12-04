package parkinglot;

import java.time.Duration;
import java.time.LocalDateTime;

public class HourlyPricing implements PricingStrategy {
    @Override
    public double calculate(Ticket ticket, LocalDateTime exitTime) {
        long minutes = Duration.between(ticket.getEntryTime(), exitTime).toMinutes();
        long hours = Math.max(1, (long) Math.ceil(minutes / 60.0)); // minimum 1 hour
        return hours * ticket.getVehicle().getType().getHourlyRate();
    }
}
