import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class BookingPage extends JFrame {
    private String movieTitle, duration, region;

    public BookingPage(String movieTitle, String duration, String region, String theatreFromHome) {
        this.movieTitle = movieTitle;
        this.duration = duration;
        this.region = region;

        setTitle("Booking - " + movieTitle);
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.BLACK);

        // ===== Top Panel =====
        JLabel title = new JLabel("🎬 " + movieTitle, SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.ORANGE);
        title.setBounds(150, 20, 400, 30);
        add(title);

        JLabel durationLabel = new JLabel("Duration: " + duration, SwingConstants.CENTER);
        durationLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        durationLabel.setForeground(Color.CYAN);
        durationLabel.setBounds(200, 55, 300, 25);
        add(durationLabel);

        // ===== Theatre Data by Region =====
        Map<String, String[]> theatresMap = new HashMap<>();
        theatresMap.put("Chennai", new String[]{"Sathyam", "PVR Velachery", "Escape", "AGS Navalur", "INOX", "EGA", "Jazz Cinemas"});
        theatresMap.put("Bengaluru", new String[]{"PVR Orion", "Cinepolis Forum", "INOX Garuda", "Urvashi", "Rockline Mall", "Phoenix Mall", "GT World"});
        theatresMap.put("Kerala", new String[]{"PVR Lulu", "Carnival Mall", "Kavitha", "Sree Theatre", "Padma", "Sree Padmanabha", "Central Cinemas"});
        theatresMap.put("Andhra", new String[]{"PVR Vijayawada", "INOX Guntur", "Cinehub Vizag", "Mohan Theatre", "Siva Complex", "Grand Mall", "Raj Cinemas"});

        String[] availableTheatres = theatresMap.getOrDefault(region, new String[]{"Default Theatre"});

        // ===== Region & Theatre =====
        JLabel regionLabel = new JLabel("Region: " + region);
        regionLabel.setForeground(Color.WHITE);
        regionLabel.setBounds(100, 95, 200, 25);
        add(regionLabel);

        JLabel theatreLabel = new JLabel("Select Theatre:");
        theatreLabel.setForeground(Color.WHITE);
        theatreLabel.setBounds(350, 95, 120, 25);
        add(theatreLabel);

        JComboBox<String> theatreCombo = new JComboBox<>(availableTheatres);
        theatreCombo.setBounds(470, 95, 150, 25);
        add(theatreCombo);

        // ===== Seat Type =====
        JLabel seatTypeLabel = new JLabel("Seat Type:");
        seatTypeLabel.setForeground(Color.WHITE);
        seatTypeLabel.setBounds(100, 130, 120, 25);
        add(seatTypeLabel);

        JComboBox<String> seatTypeCombo = new JComboBox<>(new String[]{"Normal - ₹150", "Premium - ₹250", "VIP - ₹400"});
        seatTypeCombo.setBounds(200, 130, 150, 25);
        add(seatTypeCombo);

        // ===== Date Selection =====
        JLabel dateLabel = new JLabel("Select Date:");
        dateLabel.setForeground(Color.WHITE);
        dateLabel.setBounds(380, 130, 100, 25);
        add(dateLabel);

        JSpinner dateSpinner = new JSpinner(new SpinnerDateModel());
        dateSpinner.setEditor(new JSpinner.DateEditor(dateSpinner, "dd/MM/yyyy"));
        dateSpinner.setBounds(480, 130, 140, 25);
        add(dateSpinner);

        // ===== Seat Layout Grid =====
        JLabel seatLayoutLabel = new JLabel("Select Your Seats:");
        seatLayoutLabel.setForeground(Color.ORANGE);
        seatLayoutLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        seatLayoutLabel.setBounds(250, 165, 200, 25);
        add(seatLayoutLabel);

        JPanel seatPanel = new JPanel(new GridLayout(5, 10, 5, 5));
        seatPanel.setBounds(80, 200, 540, 200);
        seatPanel.setBackground(Color.DARK_GRAY);
        add(seatPanel);

        ArrayList<String> selectedSeats = new ArrayList<>();

        for (char row = 'A'; row <= 'E'; row++) {
            for (int col = 1; col <= 10; col++) {
                String seatId = row + String.valueOf(col);
                JButton seatBtn = new JButton(seatId);
                seatBtn.setFocusPainted(false);
                seatBtn.setBackground(Color.LIGHT_GRAY);

                seatBtn.addActionListener(e -> {
                    if (selectedSeats.contains(seatId)) {
                        selectedSeats.remove(seatId);
                        seatBtn.setBackground(Color.LIGHT_GRAY);
                    } else {
                        selectedSeats.add(seatId);
                        seatBtn.setBackground(Color.GREEN);
                    }
                });
                seatPanel.add(seatBtn);
            }
        }

        // ===== Buttons =====
        JButton confirmBtn = new JButton("Confirm Booking");
        confirmBtn.setBackground(Color.GREEN);
        confirmBtn.setBounds(180, 430, 160, 35);
        add(confirmBtn);

        JButton homeBtn = new JButton("Back to Home");
        homeBtn.setBackground(Color.LIGHT_GRAY);
        homeBtn.setBounds(370, 430, 160, 35);
        add(homeBtn);

        // ===== Confirm Booking Logic =====
        confirmBtn.addActionListener(e -> {
            if (selectedSeats.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please select at least one seat!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String theatre = (String) theatreCombo.getSelectedItem();
            String seatType = (String) seatTypeCombo.getSelectedItem();
            int pricePerSeat = seatType.startsWith("Premium") ? 250 : seatType.startsWith("VIP") ? 400 : 150;
            int totalPrice = pricePerSeat * selectedSeats.size();
            LocalDate date = LocalDate.now();

            saveBookingToFile(movieTitle, region, theatre, seatType, selectedSeats, date, totalPrice);
            showAnimatedPopup(selectedSeats);
        });

        // ===== Back to Home =====
        homeBtn.addActionListener(e -> {
            new HomePage();
            dispose();
        });

        setVisible(true);
    }

    // ===== Save Booking Info =====
    private void saveBookingToFile(String movie, String region, String theatre, String seatType, java.util.List<String> seats, LocalDate date, int total) {
        try {
            File file = new File("data/bookings.txt");
            file.getParentFile().mkdirs();
            FileWriter writer = new FileWriter(file, true);
            writer.write("Movie: " + movie + " | Region: " + region + " | Theatre: " + theatre +
                    " | Seat Type: " + seatType + " | Seats: " + seats +
                    " | Date: " + date + " | Total: ₹" + total + "\n");
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ===== Animated Popup =====
    private void showAnimatedPopup(ArrayList<String> seats) {
        JDialog popup = new JDialog(this, "Booking Confirmed!", true);
        popup.setSize(380, 220);
        popup.setLocationRelativeTo(this);
        popup.setUndecorated(true);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(25, 25, 25));
        panel.setBorder(BorderFactory.createLineBorder(Color.ORANGE, 3));

        JLabel message = new JLabel("<html><center>🎉 Booking Confirmed!<br>"
                + "Your seats: " + String.join(", ", seats)
                + "<br>Enjoy your movie! 🍿</center></html>");
        message.setFont(new Font("Segoe UI", Font.BOLD, 18));
        message.setForeground(Color.YELLOW);
        message.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(message, BorderLayout.CENTER);

        JButton okButton = new JButton("OK");
        okButton.setBackground(Color.ORANGE);
        okButton.setForeground(Color.BLACK);
        okButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        okButton.addActionListener(e -> popup.dispose());
        panel.add(okButton, BorderLayout.SOUTH);

        popup.add(panel);

        // Simple fade-in animation
        new Thread(() -> {
            for (float i = 0.0f; i <= 1.0f; i += 0.1f) {
                try {
                    Thread.sleep(50);
                } catch (InterruptedException ignored) {}
                popup.setOpacity(i);
            }
        }).start();

        popup.setOpacity(0f);
        popup.setVisible(true);
    }
}
