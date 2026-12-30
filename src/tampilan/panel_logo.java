package tampilan;

import java.awt.*;
import javax.swing.*;

/**
 
 */
public class panel_logo extends JPanel {

    // ===== UBAH TEKS DI SINI =====
    private String teksAtas      = "TOKO TEMBAKAU";
    private String teksUtama1    = "PRATAMA";   // bagian kata pertama (warna 1)
    private String teksUtama2    = "JAYO";   // bagian kata kedua (warna 2)
    private String teksTagline   = "Menjual Bahan-bahan Tingweh";

    // ===== UBAH WARNA DI SINI =====
    private Color warnaAtas    = new Color(120, 120, 120); // abu-abu
    private Color warnaUtama1  = new Color(0, 200, 80);   // biru (GRIYA)
    private Color warnaUtama2  = new Color(0, 100, 0);   // pink/magenta (WARNA)
    private Color warnaTagline = new Color(120, 120, 120); // abu-abu

    public panel_logo() {
        buildUI();
    }

    // Constructor dengan teks custom (opsional)
    public panel_logo(String teksAtas, String teksUtama1, String teksUtama2, String teksTagline) {
        this.teksAtas    = teksAtas;
        this.teksUtama1  = teksUtama1;
        this.teksUtama2  = teksUtama2;
        this.teksTagline = teksTagline;
        buildUI();
    }

    private void buildUI() {
        setOpaque(false); // transparan, supaya background tetap terlihat
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));

        // ── LOGO BENTUK GEOMETRIS ────────────────────────────
        JPanel logoShape = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int w = getWidth();
                int h = getHeight();

                // Segitiga kiri (pink/magenta)
                g2.setColor(warnaUtama2);
                Polygon tri1 = new Polygon();
                tri1.addPoint(w / 2, 0);
                tri1.addPoint(0, h);
                tri1.addPoint(w / 2, h);
                g2.fillPolygon(tri1);

                // Segitiga kanan (biru)
                g2.setColor(warnaUtama1);
                Polygon tri2 = new Polygon();
                tri2.addPoint(w / 2, 0);
                tri2.addPoint(w, h);
                tri2.addPoint(w / 2, h);
                g2.fillPolygon(tri2);

                // Segitiga kecil tengah-atas (abu tua) sebagai aksen
                g2.setColor(new Color(255, 215, 0, 180));
                Polygon tri3 = new Polygon();
                tri3.addPoint(w / 2, 0);
                tri3.addPoint((int) (w * 0.35), (int) (h * 0.45));
                tri3.addPoint((int) (w * 0.65), (int) (h * 0.45));
                g2.fillPolygon(tri3);
            }
        };
        logoShape.setOpaque(false);
        logoShape.setPreferredSize(new Dimension(50, 40));
        logoShape.setMaximumSize(new Dimension(50, 40));
        logoShape.setAlignmentX(Component.CENTER_ALIGNMENT);

        // ── TEKS ATAS (kecil) ─────────────────────────────────
        JLabel lblAtas = new JLabel(teksAtas);
        lblAtas.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblAtas.setForeground(warnaAtas);
        lblAtas.setAlignmentX(Component.CENTER_ALIGNMENT);
        // beri jarak antar huruf agar mirip contoh
        lblAtas.setText(spasiHuruf(teksAtas));

        // ── TEKS UTAMA (besar, 2 warna) ──────────────────────
        JPanel utamaPanel = new JPanel();
        utamaPanel.setOpaque(false);
        utamaPanel.setLayout(new BoxLayout(utamaPanel, BoxLayout.X_AXIS));
        utamaPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblUtama1 = new JLabel(teksUtama1 + " ");
        lblUtama1.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblUtama1.setForeground(warnaUtama1);

        JLabel lblUtama2 = new JLabel(teksUtama2);
        lblUtama2.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblUtama2.setForeground(warnaUtama2);

        utamaPanel.add(lblUtama1);
        utamaPanel.add(lblUtama2);

        // ── TAGLINE ────────────────────────────────────────────
        JLabel lblTagline = new JLabel(teksTagline);
        lblTagline.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblTagline.setForeground(warnaTagline);
        lblTagline.setAlignmentX(Component.CENTER_ALIGNMENT);

        // ── SUSUN SEMUA ───────────────────────────────────────
        add(logoShape);
        add(Box.createVerticalStrut(4));
        add(lblAtas);
        add(Box.createVerticalStrut(2));
        add(utamaPanel);
        add(Box.createVerticalStrut(2));
        add(lblTagline);
    }

    /** Tambah spasi antar huruf, contoh "TOKO" -> "T O K O" */
    private String spasiHuruf(String teks) {
        StringBuilder sb = new StringBuilder();
        for (char c : teks.toCharArray()) {
            if (c == ' ') {
                sb.append("   ");
            } else {
                sb.append(c).append(" ");
            }
        }
        return sb.toString().trim();
    }
}