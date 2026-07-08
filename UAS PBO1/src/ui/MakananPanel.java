package ui;

import KONEKSI.koneksi;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.*;

public class MakananPanel extends JPanel {

    private JTable table;
    private DefaultTableModel model;
    private TableRowSorter<DefaultTableModel> sorter;
    private JTextField txtSearch;

    public MakananPanel() {
        setLayout(new BorderLayout(0, 15));
        setBackground(Palette.BG);
        setBorder(new EmptyBorder(40, 45, 40, 45));

        add(buildHeader(), BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"ID", "Nama Makanan", "Kategori", "Harga", "Stok"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        table = new JTable(model);
        styleTable(table);

        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(Palette.BORDER, 1));
        add(scrollPane, BorderLayout.CENTER);

        add(buildFooter(), BorderLayout.SOUTH);

        tampilkanData();
    }

    private void styleTable(JTable table) {
        table.setRowHeight(34);
        table.setForeground(Palette.TEXT_DARK);
        table.setBackground(Palette.CARD);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setGridColor(Palette.BORDER);
        table.setSelectionBackground(new Color(240, 230, 210));
        table.setSelectionForeground(Palette.TEXT_DARK);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.getTableHeader().setBackground(Palette.NAVBAR);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setPreferredSize(new Dimension(0, 40));
        table.setFillsViewportHeight(true);
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Palette.BG);

        JLabel title = new JLabel("Data Makanan");
        title.setFont(new Font("Georgia", Font.BOLD, 24));
        title.setForeground(Palette.TEXT_DARK);
        header.add(title, BorderLayout.WEST);

        JPanel searchWrap = new JPanel(new BorderLayout());
        searchWrap.setBackground(Palette.CARD);
        searchWrap.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Palette.BORDER),
                new EmptyBorder(6, 12, 6, 12)));
        searchWrap.setPreferredSize(new Dimension(260, 36));

        JLabel searchLabel = new JLabel("Cari  ");
        searchLabel.setForeground(Palette.TEXT_MUTED);
        searchLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        txtSearch = new JTextField();
        txtSearch.setOpaque(true);
        txtSearch.setForeground(Color.BLACK);
        txtSearch.setBackground(Color.WHITE);
        txtSearch.setCaretColor(Color.BLACK);
        txtSearch.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        txtSearch.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) { filterTable(); }
        });

        searchWrap.add(searchLabel, BorderLayout.WEST);
        searchWrap.add(txtSearch, BorderLayout.CENTER);
        header.add(searchWrap, BorderLayout.EAST);

        return header;
    }

    private JPanel buildFooter() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        footer.setBackground(Palette.BG);

        JButton btnTambah = buildButton("+  Tambah Data", Palette.ACCENT, Palette.NAVBAR);
        JButton btnRefresh = buildButton("Refresh", Palette.NAVBAR, Color.WHITE);
        JButton btnHapus = buildButton("Hapus", Palette.DANGER, Color.WHITE);

        btnTambah.addActionListener(e -> {
            Window owner = SwingUtilities.getWindowAncestor(this);
            MakananDialog dialog = new MakananDialog((Frame) owner, this);
            dialog.setVisible(true);
        });
        btnRefresh.addActionListener(e -> tampilkanData());
        btnHapus.addActionListener(e -> hapusData());

        footer.add(btnTambah);
        footer.add(btnRefresh);
        footer.add(btnHapus);
        return footer;
    }

    private JButton buildButton(String text, Color bg, Color fg) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBorder(new EmptyBorder(10, 22, 10, 22));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void filterTable() {
        String text = txtSearch.getText().trim();
        sorter.setRowFilter(text.isEmpty() ? null : RowFilter.regexFilter("(?i)" + text, 1));
    }

    public void tampilkanData() {
        model.setRowCount(0);
        String sql = "SELECT id_makanan, nama_makanan, kategori, harga, stok FROM makanan";
        try (Connection conn = koneksi.getConnection()) {
            if (conn == null) {
                JOptionPane.showMessageDialog(this, "Tidak dapat terhubung ke database. Pastikan Laragon (MySQL) sedang berjalan.");
                return;
            }
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {
                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getInt("id_makanan"),
                        rs.getString("nama_makanan"),
                        rs.getString("kategori"),
                        rs.getDouble("harga"),
                        rs.getInt("stok")
                    });
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal mengambil data: " + e.getMessage());
        }
    }

    private void hapusData() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang ingin dihapus terlebih dahulu.");
            return;
        }
        int modelRow = table.convertRowIndexToModel(row);
        int id = (int) model.getValueAt(modelRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Yakin ingin menghapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        String sql = "DELETE FROM makanan WHERE id_makanan = ?";
        try (Connection conn = koneksi.getConnection()) {
            if (conn == null) {
                JOptionPane.showMessageDialog(this, "Tidak dapat terhubung ke database.");
                return;
            }
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, id);
                pstmt.executeUpdate();
                JOptionPane.showMessageDialog(this, "Data berhasil dihapus.");
                tampilkanData();
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menghapus data: " + e.getMessage());
        }
    }
}
