package tampilan;

import java.awt.*;
import java.awt.print.*;
import java.sql.*;
import java.util.HashMap;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import koneksi1.koneksi1;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;
import net.sf.jasperreports.engine.JasperCompileManager;
        


public class LaporanStokBarang extends javax.swing.JPanel {

    private final Connection conn = new koneksi1().connect();
    private DefaultTableModel tabmode;
    private JTable tbl;
    private JLabel lblTotalJenis, lblTotalStok, lblStokMenipis, lblStokHabis;

    private final int BATAS_MENIPIS = 10;

    private final Color HIJAU_TUA  = new Color(0, 100, 0);
    private final Color HIJAU_MUDA = new Color(232, 255, 232);
    private final Color ABU        = new Color(245, 245, 245);
    private final Color MERAH      = new Color(200, 0, 0);
    private final Color KUNING     = new Color(230, 180, 0);
    private final Color BIRU       = new Color(30, 100, 200);

    public LaporanStokBarang() {
        buildUI();
        loadData();
    }

    private void buildUI() {
        setLayout(new BorderLayout(0, 0));
        setBackground(Color.WHITE);

        // ── HEADER ──────────────────────────────────────────────
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HIJAU_TUA);
        header.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));

        JPanel judulPanel = new JPanel();
        judulPanel.setLayout(new BoxLayout(judulPanel, BoxLayout.Y_AXIS));
        judulPanel.setOpaque(false);

        JLabel lblJudul = new JLabel("LAPORAN STOK BARANG");
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblJudul.setForeground(Color.WHITE);

        JLabel lblSub = new JLabel("Rekap seluruh stok barang di gudang saat ini");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSub.setForeground(new Color(200, 255, 200));

        judulPanel.add(lblJudul);
        judulPanel.add(lblSub);
        header.add(judulPanel, BorderLayout.WEST);

        JLabel iconReport = new JLabel("\uD83D\uDCCA");
        iconReport.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 34));
        header.add(iconReport, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // ── BODY ─────────────────────────────────────────────────
        JPanel body = new JPanel(new BorderLayout(0, 12));
        body.setBackground(Color.WHITE);
        body.setBorder(BorderFactory.createEmptyBorder(16, 20, 8, 20));

        // Kartu ringkasan
        JPanel ringkasan = new JPanel(new GridLayout(1, 4, 12, 0));
        ringkasan.setOpaque(false);

        lblTotalJenis  = new JLabel("0", SwingConstants.CENTER);
        lblTotalStok   = new JLabel("0", SwingConstants.CENTER);
        lblStokMenipis = new JLabel("0", SwingConstants.CENTER);
        lblStokHabis   = new JLabel("0", SwingConstants.CENTER);

        ringkasan.add(buatKartu("Jenis Barang",          lblTotalJenis,  HIJAU_TUA));
        ringkasan.add(buatKartu("Total Stok (unit)",     lblTotalStok,   BIRU));
        ringkasan.add(buatKartu("Stok Menipis (<" + BATAS_MENIPIS + ")", lblStokMenipis, KUNING));
        ringkasan.add(buatKartu("Stok Habis",            lblStokHabis,   MERAH));

        body.add(ringkasan, BorderLayout.NORTH);

        // Tabel
        String[] kolom = {"ID Barang", "Nama Barang", "Kategori", "Harga", "Stok", "Status"};
        tabmode = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };

        tbl = new JTable(tabmode);
        tbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tbl.setRowHeight(32);
        tbl.setShowGrid(true);
        tbl.setGridColor(new Color(225, 225, 225));
        tbl.setSelectionBackground(new Color(180, 230, 180));
        tbl.setSelectionForeground(Color.BLACK);

        JTableHeader th = tbl.getTableHeader();
        th.setFont(new Font("Segoe UI", Font.BOLD, 13));
        th.setBackground(HIJAU_TUA);
        th.setForeground(Color.WHITE);
        th.setPreferredSize(new Dimension(0, 38));

        tbl.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val,
                    boolean sel, boolean foc, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, val, sel, foc, row, col);
                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                int stok = 0;
                try { stok = Integer.parseInt(t.getValueAt(row, 5).toString()); } catch (Exception ex) {}
                if (sel) {
                    c.setBackground(new Color(180, 230, 180));
                } else if (stok <= 0) {
                    c.setBackground(new Color(255, 220, 220));
                } else if (stok < BATAS_MENIPIS) {
                    c.setBackground(new Color(255, 250, 205));
                } else {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : HIJAU_MUDA);
                }
                return c;
            }
        });

        JScrollPane scroll = new JScrollPane(tbl);
        scroll.setBorder(new LineBorder(new Color(220, 220, 220), 1));
        scroll.getViewport().setBackground(Color.WHITE);
        body.add(scroll, BorderLayout.CENTER);

        add(body, BorderLayout.CENTER);

        // ── FOOTER ───────────────────────────────────────────────
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        footer.setBackground(ABU);
        footer.setBorder(new MatteBorder(1, 0, 0, 0, new Color(220, 220, 220)));

        JButton btnRefresh = buatTombol("\uD83D\uDD04  Refresh", BIRU);
        btnRefresh.addActionListener(e -> loadData());

        JButton btnPrint = buatTombol("\uD83D\uDDA8  Print Laporan", HIJAU_TUA);
        btnPrint.addActionListener(e -> cetakLaporan());

        footer.add(btnRefresh);
        footer.add(btnPrint);
        add(footer, BorderLayout.SOUTH);
    }

    private JPanel buatKartu(String judul, JLabel nilaiLabel, Color warna) {
        JPanel kartu = new JPanel();
        kartu.setLayout(new BoxLayout(kartu, BoxLayout.Y_AXIS));
        kartu.setBackground(Color.WHITE);
        kartu.setBorder(new CompoundBorder(
            new LineBorder(warna, 1, true),
            BorderFactory.createEmptyBorder(10, 14, 10, 14)));

        nilaiLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        nilaiLabel.setForeground(warna);
        nilaiLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblJudul = new JLabel(judul);
        lblJudul.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblJudul.setForeground(Color.GRAY);
        lblJudul.setAlignmentX(Component.LEFT_ALIGNMENT);

        kartu.add(nilaiLabel);
        kartu.add(Box.createVerticalStrut(4));
        kartu.add(lblJudul);
        return kartu;
    }

    private JButton buatTombol(String teks, Color bg) {
        JButton btn = new JButton(teks);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);
        return btn;
    }

    private void loadData() {
        tabmode.setRowCount(0);
        int totalJenis = 0, totalStok = 0, menipis = 0, habis = 0;

        String sql = "SELECT b.id_barang, b.nama_barang, k.nama_kategori, b.harga, b.stok "
                   + "FROM barang1 b "
                   + "LEFT JOIN kategori k ON b.id_kategori = k.id_kategori "
                   + "ORDER BY b.nama_barang ASC";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int stok = rs.getInt("stok");
                String status;
                if (stok <= 0)            { status = "Habis";   habis++;   }
                else if (stok < BATAS_MENIPIS) { status = "Menipis"; menipis++; }
                else                      { status = "Aman"; }

                tabmode.addRow(new Object[]{
                    rs.getString("id_barang"),
                    rs.getString("nama_barang"),
                    rs.getString("nama_kategori") == null ? "-" : rs.getString("nama_kategori"),
                    rs.getDouble("harga"),
                    stok,
                    status
                });
                totalJenis++;
                totalStok += stok;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }

        lblTotalJenis.setText(String.valueOf(totalJenis));
        lblTotalStok.setText(String.valueOf(totalStok));
        lblStokMenipis.setText(String.valueOf(menipis));
        lblStokHabis.setText(String.valueOf(habis));
    }

    // ── Method cetak menggunakan JasperReports ─────────────────
   public void cetakLaporan() {
    try {
        // Suppress JasperReports warnings
        java.util.logging.Logger.getLogger("net.sf.jasperreports")
            .setLevel(java.util.logging.Level.SEVERE);
        
        String jasperPath = "C:/Users/ThinkPad/Documents/NetBeansProjects/Aplikasi_Warehouse/src/tampilan/LaporanStok.jasper";
        
        HashMap parameter = new HashMap();
        JasperPrint print = JasperFillManager.fillReport(jasperPath, parameter, conn);
        JasperViewer.viewReport(print, false);
        
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Gagal cetak laporan: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
    }
}
}