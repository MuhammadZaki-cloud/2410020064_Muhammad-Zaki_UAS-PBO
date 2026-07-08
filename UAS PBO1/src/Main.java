import ui.MainFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.plaf.metal.MetalLookAndFeel;
import java.awt.Color;

/**
 *
 * @author Kyraa
 */
public class Main {
    public static void main(String[] args) {
        // PENTING: paksa pakai Look and Feel "Metal" bawaan Java (bukan tema
        // Windows). Ini menghindari bug lama Java Swing di Windows (terutama
        // saat dark mode aktif) yang membuat teks pada JTextField tampak
        // tidak terlihat (putih di atas putih) walau data sebenarnya terketik
        // dengan benar.
        try {
            UIManager.setLookAndFeel(new MetalLookAndFeel());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Pengaman tambahan: paksa warna teks & latar komponen input selalu
        // hitam-di-atas-putih.
        UIManager.put("TextField.foreground", Color.BLACK);
        UIManager.put("TextField.background", Color.WHITE);
        UIManager.put("TextField.caretForeground", Color.BLACK);
        UIManager.put("TextArea.foreground", Color.BLACK);
        UIManager.put("TextArea.background", Color.WHITE);

        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
