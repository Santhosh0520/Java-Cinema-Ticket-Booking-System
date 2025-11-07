import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

public class TheatrePage extends JFrame {
    public TheatrePage(String region) {
        setTitle("CineBookPro - Select Theatre (" + region + ")");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Select a Theatre in " + region, SwingConstants.CENTER);
        title.setFont(new Font("Poppins", Font.BOLD, 22));
        title.setForeground(new Color(0x1E90FF));
        add(title, BorderLayout.NORTH);

        // Theatres by region
        HashMap<String, String[]> theatres = new HashMap<>();
        theatres.put("Chennai", new String[]{"PVR Skywalk", "AGS Villivakkam", "Rohini Silver Screens", "Luxe Cinemas", "Sangam", "INOX Chennai"});
        theatres.put("Bengaluru", new String[]{"PVR Koramangala", "Inox Garuda Mall", "Cinepolis Binnypet", "Orion Mall Screens", "Vega City", "Sandhya Cinemas"});
        theatres.put("Kerala", new String[]{"Aries Plex Trivandrum", "PVR Lulu Kochi", "Carnival Cinemas", "Cinepolis Centre Square", "Crown Cinemas", "Kavitha Theatre"});
        theatres.put("Andhra Pradesh", new String[]{"PVR Vijayawada", "Inox Guntur", "Rajahmundry CineHub", "Cinepolis Vizag", "SV Multiplex", "Satyam Theatres"});

        JPanel grid = new JPanel(new GridLayout(3, 2, 20, 20));
        grid.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));

        for (String t : theatres.get(region)) {
            JButton btn = new JButton(t);
            btn.setFont(new Font("Poppins", Font.PLAIN, 16));
            btn.setBackground(new Color(0xFFD580));
            btn.addActionListener(e -> {
                new HomePage(region, t);
                dispose();
            });
            grid.add(btn);
        }

        add(grid, BorderLayout.CENTER);
        setVisible(true);
    }
}
