/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tampilan;
import java.awt.*;
import java.sql.*;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Locale;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import koneksi1.koneksi1;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;
/**
 *
 * @author ThinkPad
 */
public class LaporanStokHabis extends javax.swing.JPanel {
    private final Connection conn = new koneksi1().connect();
    private DefaultTableModel tabmode;
    private JTable tbl;
    private JLabel lblJumlah;
 
    private final Color HIJAU_TUA = new Color(0, 100, 0);
    private final Color ABU       = new Color(245, 245, 245);
    private final Color MERAH     = new Color(200, 0, 0);
    private final Color BIRU      = new Color(30, 100, 200);
 
    private final DecimalFormat fmtRupiah = new DecimalFormat("'Rp' #,##0",
            new DecimalFormatSymbols(new Locale("id", "ID")));
    private final SimpleDateFormat fmtTgl = new SimpleDateFormat("dd/MM/yyyy");
 
    public LaporanStokHabis() {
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
 
        JLabel lblJudul = new JLabel("LAPORAN STOK HABIS");
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblJudul.setForeground(Color.WHITE);
 
        JLabel lblSub = new JLabel("Barang yang stoknya 0 dan perlu dipesan ulang");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSub.setForeground(new Color(200, 255, 200));
 
        judulPanel.add(lblJudul);
        judulPanel.add(lblSub);
        header.add(judulPanel, BorderLayout.WEST);
 
        JLabel iconReport = new JLabel("\u26A0");
        iconReport.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 34));
        iconReport.setForeground(new Color(255, 215, 0));
        header.add(iconReport, BorderLayout.EAST);
 
        add(header, BorderLayout.NORTH);
 
        // ── BODY ─────────────────────────────────────────────────
        JPanel body = new JPanel(new BorderLayout(0, 12));
        body.setBackground(Color.WHITE);
        body.setBorder(BorderFactory.createEmptyBorder(16, 20, 8, 20));
 
        // Kartu ringkasan
        JPanel ringkasan = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        ringkasan.setOpaque(false);
        lblJumlah = new JLabel("0");
        ringkasan.add(buatKartu("Barang Stok Habis", lblJumlah, MERAH));
        body.add(ringkasan, BorderLayout.NORTH);
 
        // Tabel
        String[] kolom = {"ID Barang", "Nama Barang", "Kategori", "Harga", "Terakhir Masuk", "Supplier Terakhir"};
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
                if (sel) {
                    c.setBackground(new Color(180, 230, 180));
                } else {
                    c.setBackground(row % 2 == 0 ? new Color(255, 235, 235) : Color.WHITE);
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
            BorderFactory.createEmptyBorder(10, 14, 10, 40)));
 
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
 
        String sql = "SELECT b.id_barang, b.nama_barang, k.nama_kategori, b.harga, "
                   + "(SELECT MAX(bm.tanggal) FROM barangmasuk bm WHERE bm.id_barang = b.id_barang) AS terakhir_masuk, "
                   + "(SELECT s.nama_supplier FROM barangmasuk bm2 "
                   + "   JOIN supplier s ON s.id_supplier = bm2.id_supplier "
                   + "  WHERE bm2.id_barang = b.id_barang "
                   + "  ORDER BY bm2.tanggal DESC, bm2.id_masuk DESC LIMIT 1) AS supplier_terakhir "
                   + "FROM barang1 b "
                   + "LEFT JOIN kategori k ON b.id_kategori = k.id_kategori "
                   + "WHERE b.stok <= 0 "
                   + "ORDER BY k.nama_kategori, b.nama_barang";
 
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
 
            while (rs.next()) {
                java.sql.Date tgl = rs.getDate("terakhir_masuk");
                String supplier = rs.getString("supplier_terakhir");
                String kategori = rs.getString("nama_kategori");
 
                tabmode.addRow(new Object[]{
                    rs.getString("id_barang"),
                    rs.getString("nama_barang"),
                    kategori == null ? "-" : kategori,
                    fmtRupiah.format(rs.getDouble("harga")),
                    tgl == null ? "-" : fmtTgl.format(tgl),
                    supplier == null ? "-" : supplier
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
 
        lblJumlah.setText(String.valueOf(tabmode.getRowCount()));
    }
 
    // ── Cetak lewat JasperReports ──────────────────────────────
    public void cetakLaporan() {
        try {
            java.util.logging.Logger.getLogger("net.sf.jasperreports")
                .setLevel(java.util.logging.Level.SEVERE);
 
            HashMap<String, Object> parameter = new HashMap<>();
            JasperPrint print = JasperFillManager.fillReport(
                getClass().getResourceAsStream("/tampilan/LaporanStokHabis.jasper"), parameter, conn);
            JasperViewer.viewReport(print, false);
 
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal cetak laporan: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
