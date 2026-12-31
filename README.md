# Ride Booking Management System Using Java Collection Framework

Console-based educational Java 17 project.

## Features
- Register riders and drivers.
- List available drivers (sorted by distance).
- Book rides, view ride details, cancel rides and complete rides.
- Driver availability is updated after booking, cancellation or completion.

## Collections used
- `HashMap<Integer, Rider>` stores riders.
- `HashMap<Integer, Driver>` stores drivers.
- `HashMap<Integer, Ride>` stores ride records.
- `ArrayList` / `List` build display lists.

## Project structure
```text
ride-booking-management-system/
├── src/
│   ├── Main.java
│   ├── Rider.java
│   ├── Driver.java
│   ├── Ride.java
│   └── RideBookingService.java
├── README.md
└── .gitignore
```

## Compile and run
Run from the project root:
```bash
javac -d out src/*.java
java -cp out Main
```
Check Java:
```bash
java -version
javac -version
```

## Fare formula
Estimated fare = Rs. 40 + (distance in km × Rs. 12). This is a demonstration formula only.

## Sample data
Two riders and three drivers are preloaded for testing.

## Limitations
Data is held in memory and is lost when the program exits. This demo does not include GPS, maps, online payments, authentication, a database, or real-time tracking.

Author: B. Abhinay
