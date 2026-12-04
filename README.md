# Parking Lot - Low Level Design (Java)

## Run
```
cd parking-lot
javac -d out src/parkinglot/*.java
java -cp out parkinglot.Main
```

## Classes
| Class | Responsibility |
|---|---|
| VehicleType | BIKE / CAR / TRUCK (also spot size + hourly rate) |
| Vehicle | number + type |
| ParkingSpot | one slot; `canFit`, `park`, `free` |
| ParkingFloor | holds spots; best-fit search |
| Ticket | entry record (vehicle, spot, floor, entry time) |
| PricingStrategy / HourlyPricing | Strategy pattern for fee calculation |
| ParkingLot | main entry point: `park()`, `unpark()`, `availableSpots()` |

## Flow
park(vehicle) -> floor.findSpot -> spot.park -> Ticket
unpark(ticketId) -> spot.free -> PricingStrategy.calculate -> fee

## Design notes
- Bike fits any spot, Car fits CAR/TRUCK, Truck fits TRUCK only; smallest fitting spot is chosen.
- `park`/`unpark` are synchronized for thread safety.
- Extend: add new PricingStrategy, payment, display board, multiple gates.
