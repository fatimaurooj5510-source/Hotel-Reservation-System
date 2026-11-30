package hotelreservation;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;

/**
 * Full GUI for the Hotel Reservation System.
 * Theme: Warm Ivory, Espresso & Champagne Gold (distinct light luxury theme).
 */
public class HotelGUI extends JFrame {

    // ── Colors & Fonts (Warm Ivory & Espresso Luxury Theme) ───────────────
    private static final Color BG_MAIN     = new Color(246, 243, 238); // Warm Ivory
    private static final Color BG_HEADER   = new Color(44, 24, 16);    // Deep Espresso
    private static final Color BG_PANEL    = new Color(255, 255, 255); // Crisp White
    private static final Color BG_SUBPANEL = new Color(240, 234, 226); // Soft Sand
    private static final Color BORDER_WARM = new Color(218, 208, 196);
    private static final Color GOLD        = new Color(197, 155, 39);  // Champagne Gold
    private static final Color GREEN       = new Color(30, 126, 72);   // Forest Green
    private static final Color RED         = new Color(185, 28, 28);   // Burgundy Red
    private static final Color BRONZE      = new Color(124, 58, 29);   // Warm Bronze
    private static final Color TEXT_MAIN   = new Color(44, 24, 16);    // Dark Espresso
    private static final Color TEXT_MUTED  = new Color(107, 91, 80);   // Warm Taupe
    private static final Color TABLE_HEAD  = new Color(62, 36, 25);    // Mahogany
    private static final Color ROW_ALT     = new Color(250, 247, 242); // Soft Cream

    private static final Font F_TITLE  = new Font("Segoe UI", Font.BOLD, 24);
    private static final Font F_HEAD   = new Font("Segoe UI", Font.BOLD, 14);
    private static final Font F_BODY   = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font F_MONO   = new Font("Consolas", Font.PLAIN, 13);
    private static final Font F_SMALL  = new Font("Segoe UI", Font.PLAIN, 11);
    private static final Font F_BIG    = new Font("Segoe UI", Font.BOLD, 20);

    // ── Data ─────────────────────────────────────────────────────────────
    private final HotelManager hotel;

    // ── Widgets ──────────────────────────────────────────────────────────
    private JLabel lblOccupied, lblRevenue, lblTotal;
    private DefaultTableModel roomTableModel, resTableModel;
    private JTable roomTable, resTable;
    private JLabel statusLabel;
    private JTabbedPane tabs;

    public HotelGUI(HotelManager hotel) {
        this.hotel = hotel;
        applyThemeDefaults();
        buildUI();
        refresh();
    }

    private void applyThemeDefaults() {
        UIManager.put("TabbedPane.background", BG_SUBPANEL);
        UIManager.put("TabbedPane.foreground", TEXT_MAIN);
        UIManager.put("TabbedPane.selected", BG_PANEL);
        UIManager.put("TabbedPane.contentAreaColor", BG_PANEL);
        UIManager.put("TabbedPane.focus", GOLD);
        UIManager.put("TabbedPane.borderHightlightColor", BORDER_WARM);
        UIManager.put("TabbedPane.darkShadow", BORDER_WARM);
        UIManager.put("TabbedPane.light", BG_PANEL);
        UIManager.put("TabbedPane.selectHighlight", GOLD);
    }

    private void buildUI() {
        setTitle("CodeAlpha Hotel Reservation System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 760);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(BG_MAIN);

        root.add(buildTopBar(), BorderLayout.NORTH);

        JPanel mainArea = new JPanel(new BorderLayout(0, 12));
        mainArea.setBackground(BG_MAIN);
        mainArea.setBorder(new EmptyBorder(12, 16, 6, 16));
        mainArea.add(buildStatsBar(), BorderLayout.NORTH);
        mainArea.add(buildTabs(), BorderLayout.CENTER);
        root.add(mainArea, BorderLayout.CENTER);
        root.add(buildStatusBar(), BorderLayout.SOUTH);

        setContentPane(root);
    }

    // ── Top Bar ───────────────────────────────────────────────────────────
    private JPanel buildTopBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(BG_HEADER);
        bar.setBorder(new EmptyBorder(14, 20, 14, 20));

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        left.setOpaque(false);
        JLabel title = new JLabel("Grand CodeAlpha Hotel");
        title.setFont(F_TITLE);
        title.setForeground(GOLD);
        left.add(title);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        right.setOpaque(false);
        JLabel sub = new JLabel("Luxury Stay | Premium Service");
        sub.setFont(F_BODY);
        sub.setForeground(new Color(220, 210, 198));
        JButton btnNew = makeButton("+ New Booking", GOLD, Color.BLACK);
        btnNew.addActionListener(e -> showBookingDialog());
        right.add(sub);
        right.add(btnNew);

        bar.add(left, BorderLayout.WEST);
        bar.add(right, BorderLayout.EAST);
        return bar;
    }

    // ── Stats Bar ─────────────────────────────────────────────────────────
    private JPanel buildStatsBar() {
        JPanel panel = new JPanel(new GridLayout(1, 3, 14, 0));
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(0, 0, 6, 0));

        lblTotal    = new JLabel("21");
        lblOccupied = new JLabel("0");
        lblRevenue  = new JLabel("$0.00");

        panel.add(makeStatCard("Total Rooms", lblTotal, BRONZE));
        panel.add(makeStatCard("Occupied Rooms", lblOccupied, RED));
        panel.add(makeStatCard("Total Revenue", lblRevenue, GREEN));
        return panel;
    }

    private JPanel makeStatCard(String title, JLabel val, Color accent) {
        JPanel card = new JPanel(new BorderLayout(0, 6));
        card.setBackground(BG_PANEL);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER_WARM, 1),
                        BorderFactory.createMatteBorder(0, 4, 0, 0, accent)),
                new EmptyBorder(14, 16, 14, 16)));
        JLabel lbl = new JLabel(title);
        lbl.setFont(F_SMALL);
        lbl.setForeground(TEXT_MUTED);
        val.setFont(F_BIG);
        val.setForeground(TEXT_MAIN);
        card.add(lbl, BorderLayout.NORTH);
        card.add(val, BorderLayout.CENTER);
        return card;
    }

    // ── Tabs ──────────────────────────────────────────────────────────────
    private JTabbedPane buildTabs() {
        tabs = new JTabbedPane();
        tabs.setBackground(BG_SUBPANEL);
        tabs.setForeground(TEXT_MAIN);
        tabs.setFont(F_HEAD);
        tabs.setOpaque(true);
        tabs.addTab("  Rooms  ", buildRoomTab());
        tabs.addTab("  Reservations  ", buildReservationTab());
        return tabs;
    }

    // ── Room Tab ──────────────────────────────────────────────────────────
    private JPanel buildRoomTab() {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setBackground(BG_PANEL);
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel filterBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        filterBar.setBackground(BG_SUBPANEL);
        filterBar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_WARM),
                new EmptyBorder(4, 8, 4, 8)));

        JLabel lbl = makeLabel("Filter:");
        String[] options = {"All Rooms", "Standard", "Deluxe", "Suite", "Available Only"};
        JComboBox<String> combo = new JComboBox<>(options);
        styleCombo(combo);

        JButton btnBook = makeButton("Book Selected Room", BRONZE, Color.WHITE);
        btnBook.addActionListener(e -> bookSelectedRoom());

        filterBar.add(lbl);
        filterBar.add(combo);
        filterBar.add(Box.createHorizontalStrut(20));
        filterBar.add(btnBook);

        String[] cols = {"Room #", "Category", "Description", "Price/Night", "Status"};
        roomTableModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        roomTable = new JTable(roomTableModel);
        styleTable(roomTable);
        roomTable.getColumnModel().getColumn(2).setPreferredWidth(320);

        combo.addActionListener(e -> filterRooms(combo.getSelectedIndex()));

        JScrollPane scroll = new JScrollPane(roomTable);
        styleScroll(scroll);

        panel.add(filterBar, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    private void filterRooms(int idx) {
        roomTableModel.setRowCount(0);
        for (Room r : hotel.getRooms().values()) {
            boolean show = switch (idx) {
                case 1 -> r.getCategory() == Room.Category.STANDARD;
                case 2 -> r.getCategory() == Room.Category.DELUXE;
                case 3 -> r.getCategory() == Room.Category.SUITE;
                case 4 -> r.isAvailable();
                default -> true;
            };
            if (show) {
                roomTableModel.addRow(new Object[]{
                        r.getRoomNumber(),
                        r.getCategoryIcon() + " " + r.getCategory(),
                        r.getDescription(),
                        String.format("$%.2f", r.getPricePerNight()),
                        r.isAvailable() ? "Available" : "Booked"
                });
            }
        }
        roomTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean sel, boolean foc, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, value, sel, foc, row, col);
                c.setFont(F_MONO);
                c.setBackground(row % 2 == 0 ? BG_PANEL : ROW_ALT);
                c.setForeground(TEXT_MAIN);
                if (!sel) {
                    if (col == 4) {
                        String v = value.toString();
                        c.setForeground(v.equals("Available") ? GREEN : RED);
                    }
                    if (col == 3) c.setForeground(BRONZE);
                }
                if (sel) { c.setBackground(BRONZE); c.setForeground(Color.WHITE); }
                return c;
            }
        });
    }

    private void bookSelectedRoom() {
        int row = roomTable.getSelectedRow();
        if (row < 0) {
            showError("Please select a room from the list.");
            return;
        }
        String statusVal = roomTableModel.getValueAt(row, 4).toString();
        if (!statusVal.equals("Available")) {
            showError("This room is already booked. Please select an available room.");
            return;
        }
        int roomNum = (int) roomTableModel.getValueAt(row, 0);
        Room room = hotel.getRooms().get(roomNum);
        showBookingDialog(room);
    }

    // ── Reservation Tab ───────────────────────────────────────────────────
    private JPanel buildReservationTab() {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setBackground(BG_PANEL);
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel actionBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        actionBar.setBackground(BG_SUBPANEL);
        actionBar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_WARM),
                new EmptyBorder(4, 8, 4, 8)));

        JButton btnView   = makeButton("View Details", BRONZE, Color.WHITE);
        JButton btnCancel = makeButton("Cancel Booking", RED, Color.WHITE);
        btnView.addActionListener(e -> viewSelectedBooking());
        btnCancel.addActionListener(e -> cancelSelectedBooking());

        actionBar.add(btnView);
        actionBar.add(btnCancel);

        String[] cols = {"Booking ID", "Guest Name", "Room", "Category", "Check-In", "Check-Out", "Nights", "Total", "Status"};
        resTableModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        resTable = new JTable(resTableModel);
        styleTable(resTable);

        JScrollPane scroll = new JScrollPane(resTable);
        styleScroll(scroll);

        panel.add(actionBar, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    // ── Booking Dialog ────────────────────────────────────────────────────
    private void showBookingDialog() { showBookingDialog(null); }

    private void showBookingDialog(Room preselectedRoom) {
        JDialog dialog = new JDialog(this, "New Reservation", true);
        dialog.setSize(520, 560);
        dialog.setLocationRelativeTo(this);
        dialog.getContentPane().setBackground(BG_MAIN);
        dialog.setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(BG_MAIN);
        form.setBorder(new EmptyBorder(20, 25, 10, 25));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 5, 6, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        JLabel title = new JLabel("Guest Information");
        title.setFont(F_HEAD);
        title.setForeground(BRONZE);
        form.add(title, gbc);

        gbc.gridwidth = 1;
        JTextField tfName  = addFormField(form, gbc, "Guest Name:", 1, "");
        JTextField tfEmail = addFormField(form, gbc, "Email:", 2, "");
        JTextField tfPhone = addFormField(form, gbc, "Phone:", 3, "");

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        JLabel roomTitle = new JLabel("Room & Dates");
        roomTitle.setFont(F_HEAD);
        roomTitle.setForeground(BRONZE);
        form.add(roomTitle, gbc);
        gbc.gridwidth = 1;

        gbc.gridx = 0; gbc.gridy = 5;
        form.add(makeLabel("Room:"), gbc);
        gbc.gridx = 1;
        String[] availRooms = hotel.getAvailableRooms(null).stream()
                .map(r -> String.format("%d - %s ($%.2f/night)", r.getRoomNumber(), r.getCategory(), r.getPricePerNight()))
                .toArray(String[]::new);
        JComboBox<String> cbRoom = new JComboBox<>(availRooms.length > 0 ? availRooms : new String[]{"No rooms available"});
        styleCombo(cbRoom);
        if (preselectedRoom != null) {
            String target = String.valueOf(preselectedRoom.getRoomNumber());
            for (int i = 0; i < cbRoom.getItemCount(); i++) {
                if (cbRoom.getItemAt(i).startsWith(target)) { cbRoom.setSelectedIndex(i); break; }
            }
        }
        form.add(cbRoom, gbc);

        JTextField tfCheckIn  = addFormField(form, gbc, "Check-In (yyyy-MM-dd):", 6, LocalDate.now().toString());
        JTextField tfCheckOut = addFormField(form, gbc, "Check-Out (yyyy-MM-dd):", 7, LocalDate.now().plusDays(2).toString());

        gbc.gridx = 0; gbc.gridy = 8;
        form.add(makeLabel("Payment:"), gbc);
        gbc.gridx = 1;
        JComboBox<String> cbPay = new JComboBox<>(new String[]{
                "Credit Card", "Debit Card", "Cash", "Mobile Pay"
        });
        styleCombo(cbPay);
        form.add(cbPay, gbc);

        gbc.gridx = 0; gbc.gridy = 9; gbc.gridwidth = 2;
        JLabel lblPrice = new JLabel("Estimated Total: $0.00");
        lblPrice.setFont(F_HEAD);
        lblPrice.setForeground(GREEN);
        lblPrice.setHorizontalAlignment(SwingConstants.CENTER);
        form.add(lblPrice, gbc);

        Runnable calcTotal = () -> {
            try {
                LocalDate ci = LocalDate.parse(tfCheckIn.getText().trim());
                LocalDate co = LocalDate.parse(tfCheckOut.getText().trim());
                if (cbRoom.getSelectedItem() != null && cbRoom.getItemCount() > 0) {
                    String sel = cbRoom.getSelectedItem().toString();
                    if (!sel.contains("No rooms")) {
                        int rNum = Integer.parseInt(sel.split(" - ")[0].trim());
                        Room r = hotel.getRooms().get(rNum);
                        if (r != null && co.isAfter(ci)) {
                            long nights = co.toEpochDay() - ci.toEpochDay();
                            lblPrice.setText(String.format("Estimated Total: $%.2f (%d night%s)",
                                    r.getPricePerNight() * nights, nights, nights > 1 ? "s" : ""));
                        }
                    }
                }
            } catch (Exception ignored) {}
        };
        calcTotal.run();
        tfCheckIn.addActionListener(e -> calcTotal.run());
        tfCheckOut.addActionListener(e -> calcTotal.run());
        cbRoom.addActionListener(e -> calcTotal.run());

        dialog.add(form, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 12));
        btnPanel.setBackground(BG_MAIN);
        JButton btnConfirm = makeButton("Confirm Booking", GREEN, Color.WHITE);
        JButton btnCancel  = makeButton("Cancel", RED, Color.WHITE);

        btnConfirm.addActionListener(e -> {
            try {
                String name  = tfName.getText().trim();
                String email = tfEmail.getText().trim();
                String phone = tfPhone.getText().trim();
                if (name.isEmpty() || email.isEmpty()) throw new Exception("Name and email are required.");
                if (cbRoom.getItemCount() == 0 || cbRoom.getSelectedItem().toString().contains("No rooms"))
                    throw new Exception("No available rooms to book.");

                String sel = cbRoom.getSelectedItem().toString();
                int rNum = Integer.parseInt(sel.split(" - ")[0].trim());
                LocalDate ci = LocalDate.parse(tfCheckIn.getText().trim());
                LocalDate co = LocalDate.parse(tfCheckOut.getText().trim());
                String pay = cbPay.getSelectedItem().toString();

                Reservation res = hotel.makeBooking(name, email, phone, rNum, ci, co, pay);
                dialog.dispose();
                showBookingConfirmation(res);
                refresh();
                tabs.setSelectedIndex(1);
                setStatus("Booking confirmed: " + res.getBookingId());
            } catch (Exception ex) {
                showError(ex.getMessage());
            }
        });

        btnCancel.addActionListener(e -> dialog.dispose());
        btnPanel.add(btnConfirm);
        btnPanel.add(btnCancel);
        dialog.add(btnPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    private void showBookingConfirmation(Reservation res) {
        String msg = String.format(
                "BOOKING CONFIRMED!\n\n" +
                "Booking ID:  %s\n" +
                "Guest:       %s\n" +
                "Room:        %d (%s)\n" +
                "Check-In:    %s\n" +
                "Check-Out:   %s\n" +
                "Duration:    %d nights\n" +
                "Total:       $%.2f\n" +
                "Payment:     %s\n\n" +
                "Thank you for choosing Grand CodeAlpha Hotel!",
                res.getBookingId(), res.getGuestName(), res.getRoomNumber(),
                res.getRoomCategory(), res.getCheckInStr(), res.getCheckOutStr(),
                res.getNights(), res.getTotalAmount(), res.getPaymentMethod()
        );
        JOptionPane.showMessageDialog(this, msg, "Booking Details", JOptionPane.INFORMATION_MESSAGE);
    }

    private void viewSelectedBooking() {
        int row = resTable.getSelectedRow();
        if (row < 0) { showError("Select a reservation to view."); return; }
        String id = resTableModel.getValueAt(row, 0).toString();
        hotel.findReservation(id).ifPresent(this::showBookingConfirmation);
    }

    private void cancelSelectedBooking() {
        int row = resTable.getSelectedRow();
        if (row < 0) { showError("Select a reservation to cancel."); return; }
        String id = resTableModel.getValueAt(row, 0).toString();
        String status = resTableModel.getValueAt(row, 8).toString();
        if (status.contains("CANCELLED")) { showError("This reservation is already cancelled."); return; }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Cancel booking " + id + "? This cannot be undone.",
                "Confirm Cancellation", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirm == JOptionPane.YES_OPTION) {
            if (hotel.cancelBooking(id)) {
                refresh();
                setStatus("Booking " + id + " cancelled successfully.");
            } else {
                showError("Could not cancel this booking.");
            }
        }
    }

    // ── Refresh ───────────────────────────────────────────────────────────
    private void refresh() {
        filterRooms(0);

        resTableModel.setRowCount(0);
        for (Reservation r : hotel.getAllReservations()) {
            resTableModel.addRow(new Object[]{
                    r.getBookingId(),
                    r.getGuestName(),
                    r.getRoomNumber(),
                    r.getRoomCategory(),
                    r.getCheckInStr(),
                    r.getCheckOutStr(),
                    r.getNights() + " night" + (r.getNights() > 1 ? "s" : ""),
                    String.format("$%.2f", r.getTotalAmount()),
                    r.getStatus().toString()
            });
        }
        resTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean sel, boolean foc, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, value, sel, foc, row, col);
                c.setFont(F_MONO);
                c.setBackground(row % 2 == 0 ? BG_PANEL : ROW_ALT);
                c.setForeground(TEXT_MAIN);
                if (!sel) {
                    if (col == 8) c.setForeground(value.toString().equals("CONFIRMED") ? GREEN : RED);
                    if (col == 7) c.setForeground(BRONZE);
                }
                if (sel) { c.setBackground(BRONZE); c.setForeground(Color.WHITE); }
                return c;
            }
        });

        lblTotal.setText(String.valueOf(hotel.getRooms().size()));
        lblOccupied.setText(String.valueOf(hotel.getOccupiedCount()));
        lblRevenue.setText(String.format("$%,.2f", hotel.getTotalRevenue()));
    }

    // ── Status Bar ────────────────────────────────────────────────────────
    private JPanel buildStatusBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(BG_HEADER);
        bar.setBorder(new EmptyBorder(6, 15, 6, 15));
        statusLabel = new JLabel("System Ready — Grand CodeAlpha Hotel");
        statusLabel.setFont(F_SMALL);
        statusLabel.setForeground(new Color(220, 210, 198));
        JLabel copy = new JLabel("CodeAlpha Hotel Reservation System — Java Swing");
        copy.setFont(F_SMALL);
        copy.setForeground(new Color(220, 210, 198));
        bar.add(statusLabel, BorderLayout.WEST);
        bar.add(copy, BorderLayout.EAST);
        return bar;
    }

    // ── Helpers ───────────────────────────────────────────────────────────
    private JTextField addFormField(JPanel panel, GridBagConstraints gbc, String label, int row, String def) {
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 1;
        panel.add(makeLabel(label), gbc);
        gbc.gridx = 1;
        JTextField tf = new JTextField(def, 20);
        styleField(tf);
        panel.add(tf, gbc);
        return tf;
    }

    private void styleTable(JTable table) {
        table.setBackground(BG_PANEL);
        table.setForeground(TEXT_MAIN);
        table.setFont(F_MONO);
        table.setRowHeight(30);
        table.setShowGrid(true);
        table.setGridColor(BORDER_WARM);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setSelectionBackground(BRONZE);
        table.setSelectionForeground(Color.WHITE);
        table.setFillsViewportHeight(true);

        JTableHeader header = table.getTableHeader();
        header.setBackground(TABLE_HEAD);
        header.setForeground(Color.WHITE);
        header.setFont(F_HEAD);
        header.setReorderingAllowed(false);
        header.setPreferredSize(new Dimension(header.getWidth(), 36));
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val,
                    boolean sel, boolean foc, int row, int col) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(t, val, sel, foc, row, col);
                lbl.setBackground(TABLE_HEAD);
                lbl.setForeground(Color.WHITE);
                lbl.setFont(F_HEAD);
                lbl.setOpaque(true);
                lbl.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 1, 1, BG_HEADER),
                        new EmptyBorder(0, 8, 0, 8)));
                return lbl;
            }
        });
    }

    private void styleScroll(JScrollPane s) {
        s.setBorder(BorderFactory.createLineBorder(BORDER_WARM));
        s.getViewport().setBackground(BG_PANEL);
    }

    private void styleField(JTextField f) {
        f.setBackground(BG_PANEL);
        f.setForeground(TEXT_MAIN);
        f.setCaretColor(TEXT_MAIN);
        f.setFont(F_MONO);
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_WARM),
                new EmptyBorder(4, 8, 4, 8)));
    }

    private void styleCombo(JComboBox<String> c) {
        c.setBackground(BG_PANEL);
        c.setForeground(TEXT_MAIN);
        c.setFont(F_MONO);
        c.setOpaque(true);
        c.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean isSelected, boolean cellHasFocus) {
                JLabel lbl = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                lbl.setFont(F_MONO);
                lbl.setBackground(isSelected ? BRONZE : BG_PANEL);
                lbl.setForeground(isSelected ? Color.WHITE : TEXT_MAIN);
                lbl.setOpaque(true);
                lbl.setBorder(new EmptyBorder(4, 8, 4, 8));
                return lbl;
            }
        });
    }

    private JButton makeButton(String text, Color bg, Color fg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFont(F_HEAD);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(8, 18, 8, 18));
        btn.addMouseListener(new MouseAdapter() {
            final Color orig = bg;
            public void mouseEntered(MouseEvent e) { btn.setBackground(bg.brighter()); }
            public void mouseExited(MouseEvent e)  { btn.setBackground(orig); }
        });
        return btn;
    }

    private JLabel makeLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(F_BODY);
        l.setForeground(TEXT_MAIN);
        return l;
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void setStatus(String msg) { statusLabel.setText(msg); }

    // ── Entry Point ───────────────────────────────────────────────────────
    public static void launch() {
        HotelManager hotel = HotelManager.load();
        if (hotel == null) hotel = new HotelManager();
        HotelManager finalHotel = hotel;
        SwingUtilities.invokeLater(() -> new HotelGUI(finalHotel).setVisible(true));
    }
}
