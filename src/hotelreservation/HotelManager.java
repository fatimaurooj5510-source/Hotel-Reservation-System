package hotelreservation;

import java.io.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Manages all hotel rooms and reservations with File I/O persistence.
 */
public class HotelManager implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final String SAVE_FILE = "hotel_data.dat";

    private Map<Integer, Room> rooms;
    private List<Reservation> reservations;
    private int bookingCounter;

    public HotelManager() {
        rooms = new LinkedHashMap<>();
        reservations = new ArrayList<>();
        bookingCounter = 1000;
        initRooms();
    }

    private void initRooms() {
        // Standard rooms (101–110) — $89/night
        for (int i = 101; i <= 110; i++) {
            rooms.put(i, new Room(i, Room.Category.STANDARD, 89.00,
                    "Comfortable room with queen bed, Wi-Fi, and city view"));
        }
        // Deluxe rooms (201–207) — $149/night
        for (int i = 201; i <= 207; i++) {
            rooms.put(i, new Room(i, Room.Category.DELUXE, 149.00,
                    "Spacious room with king bed, premium amenities, and balcony"));
        }
        // Suites (301–304) — $299/night
        for (int i = 301; i <= 304; i++) {
            rooms.put(i, new Room(i, Room.Category.SUITE, 299.00,
                    "Luxury suite with living area, jacuzzi, and panoramic view"));
        }
    }

    // ── Booking ───────────────────────────────────────────────────────────
    public Reservation makeBooking(String guestName, String guestEmail, String guestPhone,
                                   int roomNumber, LocalDate checkIn, LocalDate checkOut,
                                   String paymentMethod) throws Exception {
        Room room = rooms.get(roomNumber);
        if (room == null) throw new Exception("Room " + roomNumber + " does not exist.");
        if (!room.isAvailable()) throw new Exception("Room " + roomNumber + " is not available.");
        if (!checkOut.isAfter(checkIn)) throw new Exception("Check-out must be after check-in.");

        String bookingId = "BK" + (++bookingCounter);
        Reservation res = new Reservation(bookingId, guestName, guestEmail, guestPhone,
                room, checkIn, checkOut, paymentMethod);
        room.setStatus(Room.Status.BOOKED);
        reservations.add(res);
        save();
        return res;
    }

    // ── Cancellation ──────────────────────────────────────────────────────
    public boolean cancelBooking(String bookingId) {
        for (Reservation r : reservations) {
            if (r.getBookingId().equals(bookingId) && r.getStatus() == Reservation.Status.CONFIRMED) {
                r.cancel();
                Room room = rooms.get(r.getRoomNumber());
                if (room != null) room.setStatus(Room.Status.AVAILABLE);
                save();
                return true;
            }
        }
        return false;
    }

    // ── Search & Filter ───────────────────────────────────────────────────
    public List<Room> getAvailableRooms(Room.Category category) {
        return rooms.values().stream()
                .filter(r -> r.isAvailable() && (category == null || r.getCategory() == category))
                .sorted(Comparator.comparingInt(Room::getRoomNumber))
                .collect(Collectors.toList());
    }

    public List<Reservation> getActiveReservations() {
        return reservations.stream()
                .filter(r -> r.getStatus() == Reservation.Status.CONFIRMED)
                .collect(Collectors.toList());
    }

    public List<Reservation> getAllReservations() {
        return Collections.unmodifiableList(reservations);
    }

    public Optional<Reservation> findReservation(String bookingId) {
        return reservations.stream()
                .filter(r -> r.getBookingId().equalsIgnoreCase(bookingId))
                .findFirst();
    }

    // ── Stats ─────────────────────────────────────────────────────────────
    public double getTotalRevenue() {
        return reservations.stream()
                .filter(r -> r.getStatus() == Reservation.Status.CONFIRMED)
                .mapToDouble(Reservation::getTotalAmount).sum();
    }

    public long getOccupiedCount() {
        return rooms.values().stream().filter(r -> !r.isAvailable()).count();
    }

    public Map<Integer, Room> getRooms() { return rooms; }

    // ── Persistence ───────────────────────────────────────────────────────
    public void save() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SAVE_FILE))) {
            oos.writeObject(this);
        } catch (IOException e) {
            System.err.println("Save error: " + e.getMessage());
        }
    }

    public static HotelManager load() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(SAVE_FILE))) {
            return (HotelManager) ois.readObject();
        } catch (Exception e) {
            return null;
        }
    }
}
