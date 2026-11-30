# CodeAlpha Hotel Reservation System

A Java Swing desktop application for searching, booking, and managing hotel rooms with category filtering, payment simulation, and persistent File I/O storage.

## Features
- **Room Categorization & Search**: 21 rooms across **Standard** (\$89/night), **Deluxe** (\$149/night), and **Suite** (\$299/night) with availability filtering.
- **Reservation & Payment Simulation**: Book rooms with guest details, check-in/check-out date validation, live total price calculation, and payment method selection (`Credit Card`, `Debit Card`, `Cash`, `Mobile Pay`).
- **Booking Management**: View full booking confirmations and cancel reservations (automatically releasing the room back to available).
- **Dashboard Metrics**: Live summary cards for Total Rooms, Occupied Rooms, and Total Revenue.
- **Persistent Storage**: Automatically saves and restores rooms and reservations via `hotel_data.dat` using Java Serialization.

## Project Structure
```
CodeAlpha_HotelReservationSystem/
├── src/hotelreservation/
│   ├── Main.java          # Application entry point
│   ├── Room.java          # Room model (Standard, Deluxe, Suite)
│   ├── Reservation.java   # Booking model & duration/total calculation
│   ├── HotelManager.java  # Business logic & File I/O persistence
│   └── HotelGUI.java      # Swing GUI dashboard & booking dialog
├── CodeAlpha_HotelReservationSystem.jar
├── Run_HotelReservation.bat  # Portable Windows 1-click launcher
└── README.md
```

## How to Run (Any Windows Laptop)
1. Double-click **`Run_HotelReservation.bat`**.
   - Automatically detects Java on the computer (checks `JAVA_HOME`, `PATH`, and common JDK folders).
   - If Java is not installed, offers to install Java 21 automatically via `winget`.
2. Or run manually via terminal:
   ```bash
   java -jar CodeAlpha_HotelReservationSystem.jar
   ```

## Build from Source
```bash
javac -d out src/hotelreservation/*.java
jar cfm CodeAlpha_HotelReservationSystem.jar out/MANIFEST.MF -C out .
```
