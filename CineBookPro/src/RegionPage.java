import javax.swing.*;
import java.awt.*;


public class RegionPage extends JFrame {
    public RegionPage() {
        setTitle("CineBookPro - Select Region");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Select Your Region", SwingConstants.CENTER);
        title.setFont(new Font("Poppins", Font.BOLD, 24));
        title.setForeground(new Color(0x1E90FF));
        add(title, BorderLayout.NORTH);

        String[] regions = {"Chennai", "Bengaluru", "Kerala", "Andhra Pradesh"};
        JPanel regionPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        regionPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        for (String region : regions) {
            JButton btn = new JButton(region);
            btn.setFont(new Font("Poppins", Font.PLAIN, 18));
            btn.setBackground(new Color(0xADD8E6));
            btn.addActionListener(e -> {
                new TheatrePage(region);
                dispose();
            });
            regionPanel.add(btn);
        }

        add(regionPanel, BorderLayout.CENTER);
        setVisible(true);
    }
}

