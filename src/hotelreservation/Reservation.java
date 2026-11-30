package hotelreservation;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * Represents a hotel reservation/booking.
 */
public class Reservation implements Serializable {
    private static final long serialVersionUID = 1L;

    public enum Status { CONFIRMED, CANCELLED }
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private String bookingId;
    private String guestName;
    private String guestEmail;
    private String guestPhone;
    private int roomNumber;
    private Room.Category roomCategory;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private double pricePerNight;
    private double totalAmount;
    private double amountPaid;
    private Status status;
    private String bookingDate;
    private String paymentMethod;

    public Reservation(String bookingId, String guestName, String guestEmail,
                       String guestPhone, Room room, LocalDate checkIn, LocalDate checkOut,
                       String paymentMethod) {
        this.bookingId = bookingId;
        this.guestName = guestName;
        this.guestEmail = guestEmail;
        this.guestPhone = guestPhone;
        this.roomNumber = room.getRoomNumber();
        this.roomCategory = room.getCategory();
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.pricePerNight = room.getPricePerNight();
        long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
        this.totalAmount = pricePerNight * nights;
        this.amountPaid = totalAmount;
        this.status = Status.CONFIRMED;
        this.bookingDate = LocalDate.now().format(FMT);
        this.paymentMethod = paymentMethod;
    }

    public long getNights() {
        return ChronoUnit.DAYS.between(checkIn, checkOut);
    }

    public void cancel() {
        this.status = Status.CANCELLED;
        this.amountPaid = 0;
    }

    // Getters
    public String getBookingId() { return bookingId; }
    public String getGuestName() { return guestName; }
    public String getGuestEmail() { return guestEmail; }
    public String getGuestPhone() { return guestPhone; }
    public int getRoomNumber() { return roomNumber; }
    public Room.Category getRoomCategory() { return roomCategory; }
    public LocalDate getCheckIn() { return checkIn; }
    public LocalDate getCheckOut() { return checkOut; }
    public double getPricePerNight() { return pricePerNight; }
    public double getTotalAmount() { return totalAmount; }
    public double getAmountPaid() { return amountPaid; }
    public Status getStatus() { return status; }
    public String getBookingDate() { return bookingDate; }
    public String getPaymentMethod() { return paymentMethod; }

    public String getCheckInStr()  { return checkIn.format(FMT); }
    public String getCheckOutStr() { return checkOut.format(FMT); }

    @Override
    public String toString() {
        return String.format("[%s] %s | Room %d | %s → %s | $%.2f | %s",
                bookingId, guestName, roomNumber, getCheckInStr(),
                getCheckOutStr(), totalAmount, status);
    }
}
