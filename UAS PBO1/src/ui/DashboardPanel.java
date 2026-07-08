package ui;

import KONEKSI.koneksi;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DashboardPanel extends JPanel {

    private JLabel lblPelanggan, lblMakanan, lblMinuman, lblSnack;

    public DashboardPanel() {
        setLayout(new BorderLayout());
        setBackground(Palette.BG);
        setBorder(new EmptyBorder(40, 45, 40, 45));

        add(buildHeader(), BorderLayout.NORTH);
        add(buildCards(), BorderLayout.CENTER);

        refreshStats();
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(Palette.BG);

        JLabel title = new JLabel("Selamat Datang di Menu Utama");
        title.setFont(new Font("Georgia", Font.BOLD, 28));
        title.setForeground(Palette.TEXT_DARK);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        String tanggal = LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy"));
        JLabel subtitle = new JLabel(tanggal);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(Palette.TEXT_MUTED);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        subtitle.setBorder(new EmptyBorder(8, 0, 30, 0));

        header.add(title);
        header.add(subtitle);
        return header;
    }

    private JPanel buildCards() {
        JPanel cardsPanel = new JPanel(new GridLayout(1, 4, 22, 0));
        cardsPanel.setBackground(Palette.BG);

        lblPelanggan = new JLabel("0");
        lblMakanan = new JLabel("0");
        lblMinuman = new JLabel("0");
        lblSnack = new JLabel("0");

        cardsPanel.add(buildCard("Pelanggan", lblPelanggan));
        cardsPanel.add(buildCard("Makanan", lblMakanan));
        cardsPanel.add(buildCard("Minuman", lblMinuman));
        cardsPanel.add(buildCard("Snack", lblSnack));

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(Palette.BG);
        wrapper.add(cardsPanel, BorderLayout.NORTH);
        return wrapper;
    }

    private JPanel buildCard(String label, JLabel valueLabel) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Palette.CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
                new MatteBorder(0, 0, 4, 0, Palette.ACCENT),
                new EmptyBorder(24, 22, 20, 22)));
        card.setPreferredSize(new Dimension(200, 145));

        valueLabel.setFont(new Font("Georgia", Font.BOLD, 38));
        valueLabel.setForeground(Palette.TEXT_DARK);
        valueLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel nameLabel = new JLabel(label.toUpperCase());
        nameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        nameLabel.setForeground(Palette.TEXT_MUTED);
        nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        nameLabel.setBorder(new EmptyBorder(8, 0, 0, 0));

        card.add(valueLabel);
        card.add(nameLabel);

        return card;
    }

    public void refreshStats() {
        lblPelanggan.setText(String.valueOf(hitungData("pelanggan")));
        lblMakanan.setText(String.valueOf(hitungData("makanan")));
        lblMinuman.setText(String.valueOf(hitungData("minuman")));
        lblSnack.setText(String.valueOf(hitungData("snack")));
    }

    private int hitungData(String tabel) {
        String sql = "SELECT COUNT(*) FROM " + tabel;
        try (Connection conn = koneksi.getConnection()) {
            if (conn == null) return 0;
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {
                if (rs.next()) return rs.getInt(1);
            }
        } catch (SQLException e) {
            // biarkan 0 kalau koneksi/tabel belum siap
        }
        return 0;
    }
}
