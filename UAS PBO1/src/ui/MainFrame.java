package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.LinkedHashMap;
import java.util.Map;

public class MainFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel contentPanel;
    private final Map<String, JButton> navButtons = new LinkedHashMap<>();
    private String activeCard = "dashboard";

    private DashboardPanel dashboardPanel;
    private PelangganPanel pelangganPanel;
    private MakananPanel makananPanel;
    private MinumanPanel minumanPanel;
    private SnackPanel snackPanel;

    public MainFrame() {
        setTitle("Projek Rumah Makan");
        setSize(1120, 690);
        setMinimumSize(new Dimension(950, 560));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(buildNavbar(), BorderLayout.NORTH);

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(Palette.BG);

        dashboardPanel = new DashboardPanel();
        pelangganPanel = new PelangganPanel();
        makananPanel = new MakananPanel();
        minumanPanel = new MinumanPanel();
        snackPanel = new SnackPanel();

        contentPanel.add(dashboardPanel, "dashboard");
        contentPanel.add(pelangganPanel, "pelanggan");
        contentPanel.add(makananPanel, "makanan");
        contentPanel.add(minumanPanel, "minuman");
        contentPanel.add(snackPanel, "snack");

        add(contentPanel, BorderLayout.CENTER);

        setActiveTab("dashboard");
    }

    private JPanel buildNavbar() {
        JPanel navbar = new JPanel();
        navbar.setLayout(new BoxLayout(navbar, BoxLayout.X_AXIS));
        navbar.setBackground(Palette.NAVBAR);
        navbar.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 30));
        navbar.setPreferredSize(new Dimension(0, 66));

        JLabel logo = new JLabel("Rumah Makan Jekk");
        logo.setForeground(Palette.ACCENT);
        logo.setFont(new Font("Georgia", Font.BOLD, 20));
        navbar.add(logo);

        navbar.add(Box.createHorizontalStrut(55));

        navbar.add(createNavButton("Menu Utama", "dashboard"));
        navbar.add(Box.createHorizontalStrut(6));
        navbar.add(createNavButton("Pelanggan", "pelanggan"));
        navbar.add(Box.createHorizontalStrut(6));
        navbar.add(createNavButton("Makanan", "makanan"));
        navbar.add(Box.createHorizontalStrut(6));
        navbar.add(createNavButton("Minuman", "minuman"));
        navbar.add(Box.createHorizontalStrut(6));
        navbar.add(createNavButton("Snack", "snack"));

        navbar.add(Box.createHorizontalGlue());

        JButton exitBtn = new JButton("Keluar");
        exitBtn.setForeground(Color.WHITE);
        exitBtn.setBackground(Palette.NAVBAR);
        exitBtn.setBorder(BorderFactory.createEmptyBorder(9, 18, 9, 18));
        exitBtn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        exitBtn.setFocusPainted(false);
        exitBtn.setContentAreaFilled(false);
        exitBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        exitBtn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) {
                exitBtn.setContentAreaFilled(true);
                exitBtn.setBackground(Palette.DANGER);
            }
            @Override public void mouseExited(MouseEvent e) {
                exitBtn.setContentAreaFilled(false);
            }
        });
        exitBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Yakin ingin keluar dari aplikasi?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) System.exit(0);
        });
        navbar.add(exitBtn);

        return navbar;
    }

    private JButton createNavButton(String text, String cardName) {
        JButton btn = new JButton(text);
        btn.setForeground(Color.WHITE);
        btn.setBackground(Palette.NAVBAR);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setBorder(BorderFactory.createEmptyBorder(9, 18, 9, 18));
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (!cardName.equals(activeCard)) {
                    btn.setContentAreaFilled(true);
                    btn.setBackground(Palette.NAVBAR_HOVER);
                }
            }
            @Override
            public void mouseExited(MouseEvent e) {
                if (!cardName.equals(activeCard)) {
                    btn.setContentAreaFilled(false);
                }
            }
        });

        btn.addActionListener(e -> {
            cardLayout.show(contentPanel, cardName);
            setActiveTab(cardName);
            switch (cardName) {
                case "dashboard" -> dashboardPanel.refreshStats();
                case "pelanggan" -> pelangganPanel.tampilkanData();
                case "makanan" -> makananPanel.tampilkanData();
                case "minuman" -> minumanPanel.tampilkanData();
                case "snack" -> snackPanel.tampilkanData();
            }
        });

        navButtons.put(cardName, btn);
        return btn;
    }

    private void setActiveTab(String cardName) {
        activeCard = cardName;
        for (Map.Entry<String, JButton> entry : navButtons.entrySet()) {
            JButton btn = entry.getValue();
            boolean isActive = entry.getKey().equals(cardName);
            btn.setContentAreaFilled(isActive);
            btn.setBackground(isActive ? Palette.ACCENT : Palette.NAVBAR);
            btn.setForeground(isActive ? Palette.NAVBAR : Color.WHITE);
            btn.setFont(new Font("Segoe UI", isActive ? Font.BOLD : Font.PLAIN, 14));
        }
    }
}
