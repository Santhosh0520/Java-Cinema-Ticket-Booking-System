import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class HomePage extends JFrame {
    private JComboBox<String> regionBox;
    private JPanel moviePanel;
    private HashMap<String, java.util.List<String>> regionTheatres;

    public HomePage() {
        setTitle("CineBookPro - Book Your Favourite Movie");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.DARK_GRAY);

        // ---------- Title ----------
        JPanel topPanel = new JPanel();
        topPanel.setBackground(Color.BLACK);
        JLabel title = new JLabel("🎬 CineBookPro - Book Your Favourite Movie");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        topPanel.add(title);
        add(topPanel, BorderLayout.NORTH);

        // ---------- Region Dropdown ----------
        JPanel regionPanel = new JPanel();
        regionPanel.setBackground(Color.BLACK);
        regionPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        JLabel regionLabel = new JLabel("Select Region: ");
        regionLabel.setForeground(Color.WHITE);
        regionBox = new JComboBox<>(new String[]{"Chennai", "Bengaluru", "Kerala", "Andhra"});
        regionPanel.add(regionLabel);
        regionPanel.add(regionBox);
        add(regionPanel, BorderLayout.SOUTH);

        // ---------- Movie Grid ----------
        moviePanel = new JPanel();
        moviePanel.setLayout(new GridLayout(3, 3, 20, 20));
        moviePanel.setBackground(Color.DARK_GRAY);
        moviePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(new JScrollPane(moviePanel), BorderLayout.CENTER);

        // ---------- Theatres by Region ----------
        regionTheatres = new HashMap<>();
        regionTheatres.put("Chennai", Arrays.asList("Sathyam", "PVR Velachery", "Escape", "AGS Navalur", "INOX", "EGA"));
        regionTheatres.put("Bengaluru", Arrays.asList("PVR Orion", "Cinepolis Forum", "INOX Garuda", "Urvashi", "Rockline Mall", "Phoenix Mall"));
        regionTheatres.put("Kerala", Arrays.asList("PVR Lulu", "Carnival Mall", "Kavitha", "Sree Theatre", "Sree Padmanabha", "New Central"));
        regionTheatres.put("Andhra", Arrays.asList("PVR Vijayawada", "INOX Guntur", "Cinehub Vizag", "Mohan Theatre", "Siva Complex", "Grand Mall"));

        loadMovies();

        regionBox.addActionListener(e -> loadMovies());
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void loadMovies() {
        moviePanel.removeAll();
        String selectedRegion = (String) regionBox.getSelectedItem();
        java.util.List<String> theatres = regionTheatres.get(selectedRegion);

        String[][] movies = {
            {"Baahubali 2", "baahubali2.jpg", "⭐ 8.2", "2h 45m"},
            {"Kantara", "kantara.jpg", "⭐ 8.4", "2h 30m"},
            {"Dude", "dude.jpg", "⭐ 7.1", "2h 10m"},
            {"Leo", "leo.jpg", "⭐ 7.9", "2h 45m"},
            {"Lik", "lik.jpg", "⭐ 6.8", "2h 20m"},
            {"Lokhah", "lokhah.jpg", "⭐ 7.3", "2h 25m"}
        };

        for (String[] movie : movies) {
            JPanel panel = new JPanel();
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            panel.setBackground(new Color(35, 35, 35));
            panel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));

            try {
                ImageIcon poster = new ImageIcon("posters/" + movie[1]);
                Image scaled = poster.getImage().getScaledInstance(280, 350, Image.SCALE_SMOOTH);
                JLabel img = new JLabel(new ImageIcon(scaled));
                img.setAlignmentX(Component.CENTER_ALIGNMENT);
                panel.add(img);
            } catch (Exception ex) {
                JLabel noImg = new JLabel("Poster Missing", SwingConstants.CENTER);
                noImg.setForeground(Color.WHITE);
                panel.add(noImg);
            }

            JLabel name = new JLabel(movie[0], SwingConstants.CENTER);
            name.setFont(new Font("Segoe UI", Font.BOLD, 16));
            name.setForeground(Color.WHITE);
            name.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(name);

            JLabel rating = new JLabel(movie[2]);
            rating.setFont(new Font("Arial", Font.PLAIN, 13));
            rating.setForeground(Color.ORANGE);
            rating.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(rating);

            JButton bookBtn = new JButton("🎟 Book Now");
            bookBtn.setBackground(new Color(0, 120, 255));
            bookBtn.setForeground(Color.WHITE);
            bookBtn.setFocusPainted(false);
            bookBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
            bookBtn.addActionListener(e -> {
                String theatre = theatres.get(new Random().nextInt(theatres.size()));
                new BookingPage(movie[0], movie[3], selectedRegion, theatre);
                dispose();
            });
            panel.add(Box.createVerticalStrut(10));
            panel.add(bookBtn);

            JButton trailerBtn = new JButton("🎥 Watch Trailer");
            trailerBtn.setBackground(new Color(255, 140, 0));
            trailerBtn.setForeground(Color.WHITE);
            trailerBtn.setFocusPainted(false);
            trailerBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
            trailerBtn.addActionListener(e -> openTrailer(movie[0]));
            panel.add(Box.createVerticalStrut(5));
            panel.add(trailerBtn);

            moviePanel.add(panel);
        }

        moviePanel.revalidate();
        moviePanel.repaint();
    }

    private void openTrailer(String movieName) {
        String link;
        switch (movieName) {
            case "Baahubali 2":
                link = "https://www.youtube.com/watch?v=G62HrubdD6o"; break;
            case "Kantara":
                link = "https://www.youtube.com/watch?v=gKJMgeEvSyE"; break;
            case "Dude":
                link = "https://www.youtube.com/watch?v=x_v9XHfNYnA"; break;
            case "Leo":
                link = "https://www.youtube.com/watch?v=Po3jStA673E"; break;
            case "Lik":
                link = "https://www.youtube.com/watch?v=TnupaGUj1R8"; break;
            case "Lokhah":
                link = "https://www.youtube.com/watch?v=qCeEvbt0zec"; break;
            default:
                link = "https://www.youtube.com";
        }
        try { Desktop.getDesktop().browse(new java.net.URI(link)); } catch (Exception ex) { ex.printStackTrace(); }
    }
}
