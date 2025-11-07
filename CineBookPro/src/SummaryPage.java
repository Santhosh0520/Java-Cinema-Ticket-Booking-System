package src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Set;

public class SummaryPage extends JPanel {
    private JFrame frame;
    private Movie movie;
    private String region;
    private String theatre;
    private Set<String> seats;
    private double totalAmount;
    private String userName;

    public SummaryPage(JFrame frame, Movie movie, String region, String theatre, Set<String> seats, double totalAmount, String userName) {
        this.frame = frame;
        this.movie = movie;
        this.region = region;
        this.theatre = theatre;
        this.seats = seats;
        this.totalAmount = totalAmount;
        this.userName = userName;

        setLayout(null);
        setBackground(new Color(25, 25, 35));

        JLabel title = new JLabel("🎬 Booking Summary");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.ORANGE);
        title.setBounds(400, 40, 400, 40);
        add(title);

        JPanel summaryCard = new JPanel();
        summaryCard.setLayout(new BoxLayout(summaryCard, BoxLayout.Y_AXIS));
        summaryCard.setBackground(new Color(40, 40, 55));
        summaryCard.setBounds(280, 120, 600, 350);
        summaryCard.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));

        summaryCard.add(Box.createVerticalStrut(20));

        JLabel greet = new JLabel("🎟️ Thank you, " + userName + "!", SwingConstants.CENTER);
        greet.setFont(new Font("Arial", Font.BOLD, 18));
        greet.setForeground(Color.WHITE);
        greet.setAlignmentX(Component.CENTER_ALIGNMENT);
        summaryCard.add(greet);

        summaryCard.add(Box.createVerticalStrut(15));

        JLabel movieLabel = createInfoLabel("Movie: " + movie.getTitle());
        JLabel theatreLabel = createInfoLabel("Theatre: " + theatre);
        JLabel regionLabel = createInfoLabel("Region: " + region);
        JLabel seatsLabel = createInfoLabel("Seats: " + seats);
        JLabel amountLabel = createInfoLabel("Total Amount: ₹" + totalAmount);

        summaryCard.add(movieLabel);
        summaryCard.add(theatreLabel);
        summaryCard.add(regionLabel);
        summaryCard.add(seatsLabel);
        summaryCard.add(amountLabel);

        summaryCard.add(Box.createVerticalStrut(30));

        add(summaryCard);

        // Buttons
        JButton downloadBtn = new JButton("💾 Download Ticket");
        downloadBtn.setBackground(Color.ORANGE);
        downloadBtn.setForeground(Color.BLACK);
        downloadBtn.setFocusPainted(false);
        downloadBtn.setFont(new Font("Arial", Font.BOLD, 14));
        downloadBtn.setBounds(340, 500, 180, 40);
        add(downloadBtn);

        JButton homeBtn = new JButton("🏠 Back to Home");
        homeBtn.setBackground(new Color(70, 130, 180));
        homeBtn.setForeground(Color.WHITE);
        homeBtn.setFocusPainted(false);
        homeBtn.setFont(new Font("Arial", Font.BOLD, 14));
        homeBtn.setBounds(540, 500, 180, 40);
        add(homeBtn);

        JButton exitBtn = new JButton("❌ Exit");
        exitBtn.setBackground(Color.RED);
        exitBtn.setForeground(Color.WHITE);
        exitBtn.setFocusPainted(false);
        exitBtn.setFont(new Font("Arial", Font.BOLD, 14));
        exitBtn.setBounds(740, 500, 100, 40);
        add(exitBtn);

        downloadBtn.addActionListener(e -> downloadTicket());
        homeBtn.addActionListener(e -> CineBookPro.switchPanel(new HomePage(frame, userName)));
        exitBtn.addActionListener(e -> System.exit(0));
    }

    private JLabel createInfoLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.PLAIN, 16));
        label.setForeground(Color.LIGHT_GRAY);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        return label;
    }

    private void downloadTicket() {
        try {
            File folder = new File("tickets");
            if (!folder.exists()) folder.mkdir();

            String fileName = "tickets/Ticket_" + movie.getTitle() + "_" + userName + "_" + System.currentTimeMillis() + ".txt";
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
                bw.write("🎬 CineBookPro - Ticket Confirmation\n");
                bw.write("====================================\n");
                bw.write("Name: " + userName + "\n");
                bw.write("Movie: " + movie.getTitle() + "\n");
                bw.write("Theatre: " + theatre + "\n");
                bw.write("Region: " + region + "\n");
                bw.write("Seats: " + seats + "\n");
                bw.write("Total Amount: ₹" + totalAmount + "\n");
                bw.write("Enjoy your show! 🍿");
            }
            JOptionPane.showMessageDialog(frame, "✅ Ticket downloaded successfully!\nSaved as " + fileName);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame, "❌ Failed to save ticket!");
            e.printStackTrace();
        }
    }
}
