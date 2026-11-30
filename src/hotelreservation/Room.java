package hotelreservation;

import java.io.Serializable;

/**
 * Represents a hotel room.
 */
public class Room implements Serializable {
    private static final long serialVersionUID = 1L;

    public enum Category { STANDARD, DELUXE, SUITE }
    public enum Status { AVAILABLE, BOOKED }

    private int roomNumber;
    private Category category;
    private double pricePerNight;
    private Status status;
    private String description;

    public Room(int roomNumber, Category category, double pricePerNight, String description) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.pricePerNight = pricePerNight;
        this.description = description;
        this.status = Status.AVAILABLE;
    }

    // Getters & Setters
    public int getRoomNumber() { return roomNumber; }
    public Category getCategory() { return category; }
    public double getPricePerNight() { return pricePerNight; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public String getDescription() { return description; }
    public boolean isAvailable() { return status == Status.AVAILABLE; }

    public String getCategoryIcon() {
        return switch (category) {
            case STANDARD -> "[STD]";
            case DELUXE   -> "[DLX]";
            case SUITE    -> "[STE]";
        };
    }

    @Override
    public String toString() {
        return String.format("Room %d [%s] - $%.2f/night - %s",
                roomNumber, category, pricePerNight, status);
    }
}
