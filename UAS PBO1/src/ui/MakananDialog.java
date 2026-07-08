package ui;

import KONEKSI.koneksi;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.*;

public class MakananDialog extends JDialog {

    private JTextField txtNama, txtKategori, txtHarga, txtStok;
    private final MakananPanel parentPanel;

    public MakananDialog(Frame owner, MakananPanel parent) {
        super(owner, "Tambah Data Makanan", true);
        this.parentPanel = parent;

        setSize(430, 460);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Palette.CARD);

        JLabel title = new JLabel("Tambah Data Makanan");
        title.setFont(new Font("Georgia", Font.BOLD, 19));
        title.setForeground(Palette.TEXT_DARK);
        title.setBorder(new EmptyBorder(22, 26, 15, 26));
        add(title, BorderLayout.NORTH);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(4, 1, 0, 16));
        formPanel.setBorder(new EmptyBorder(0, 26, 10, 26));
        formPanel.setBackground(Palette.CARD);

        txtNama = new JTextField();
        txtKategori = new JTextField();
        txtHarga = new JTextField();
        txtStok = new JTextField();

        formPanel.add(buildFieldRow("Nama Makanan", txtNama));
        formPanel.add(buildFieldRow("Kategori", txtKategori));
        formPanel.add(buildFieldRow("Harga (Rp)", txtHarga));
        formPanel.add(buildFieldRow("Stok", txtStok));

        add(formPanel, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 16));
        btnPanel.setBackground(Palette.CARD);

        JButton btnBatal = new JButton("Batal");
        btnBatal.setFocusPainted(false);
        btnBatal.setBackground(Palette.CARD);
        btnBatal.setForeground(Palette.TEXT_DARK);
        btnBatal.setBorder(BorderFactory.createLineBorder(Palette.BORDER));
        btnBatal.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBatal.addActionListener(e -> dispose());

        JButton btnSimpan = new JButton("Simpan");
        btnSimpan.setBackground(Palette.ACCENT);
        btnSimpan.setForeground(Palette.NAVBAR);
        btnSimpan.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnSimpan.setFocusPainted(false);
        btnSimpan.setBorder(new EmptyBorder(9, 22, 9, 22));
        btnSimpan.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSimpan.addActionListener(e -> simpanData());

        btnPanel.add(btnBatal);
        btnPanel.add(btnSimpan);
        add(btnPanel, BorderLayout.SOUTH);

        // Perbaikan: paksa layout & gambar ulang begitu jendela benar-benar
        // tampil di layar, supaya teks di kotak input langsung terlihat
        // tanpa perlu resize manual oleh pengguna.
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                revalidate();
                repaint();
            }
        });
    }

    private JPanel buildFieldRow(String label, JTextField field) {
        JPanel row = new JPanel(new BorderLayout(0, 5));
        row.setBackground(Palette.CARD);

        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lbl.setForeground(Palette.TEXT_MUTED);

        // Pastikan teks yang diketik selalu terlihat jelas (hitam di atas putih),
        // tidak bergantung pada tema sistem operasi (mis. dark mode Windows).
        field.setOpaque(true);
        field.setForeground(Color.BLACK);
        field.setBackground(Color.WHITE);
        field.setCaretColor(Color.BLACK);
        field.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        // Kunci tinggi tetap supaya tidak bergantung pada perhitungan ukuran
        // otomatis yang kadang meleset saat jendela pertama kali tampil.
        field.setPreferredSize(new Dimension(220, 38));
        field.setMinimumSize(new Dimension(100, 38));

        row.add(lbl, BorderLayout.NORTH);
        row.add(field, BorderLayout.CENTER);
        return row;
    }

    private void simpanData() {
        String nama = txtNama.getText().trim();
        String kategori = txtKategori.getText().trim();
        String hargaStr = txtHarga.getText().trim();
        String stokStr = txtStok.getText().trim();

        if (nama.isEmpty() || hargaStr.isEmpty() || stokStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama, harga, dan stok wajib diisi.");
            return;
        }

        double harga;
        int stok;
        try {
            harga = Double.parseDouble(hargaStr);
            stok = Integer.parseInt(stokStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Harga dan stok harus berupa angka.");
            return;
        }

        Connection conn = koneksi.getConnection();
        if (conn == null) {
            JOptionPane.showMessageDialog(this, "Tidak dapat terhubung ke database. Pastikan Laragon (MySQL) sedang berjalan.");
            return;
        }

        String sql = "INSERT INTO makanan (nama_makanan, kategori, harga, stok) VALUES (?, ?, ?, ?)";
        try (conn; PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nama);
            pstmt.setString(2, kategori);
            pstmt.setDouble(3, harga);
            pstmt.setInt(4, stok);
            pstmt.executeUpdate();

            JOptionPane.showMessageDialog(this, "Data berhasil disimpan.");
            parentPanel.tampilkanData();
            dispose();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan data: " + ex.getMessage());
        }
    }
}
