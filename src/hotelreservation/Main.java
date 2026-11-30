package hotelreservation;

import javax.swing.UIManager;

/**
 * Entry point for the CodeAlpha Hotel Reservation System.
 */
public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {}
        HotelGUI.launch();
    }
}
