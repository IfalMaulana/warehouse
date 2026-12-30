/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tampilan;

import java.awt.*;
import java.awt.print.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
/**
 *
 * @author ThinkPad
 */
public class LaporanMasuk extends JDialog {
    private String jenis;        // "TAMBAH", "UBAH", "HAPUS"
    private String idMasuk;
    private String idBarang;
    private String idSupplier;
    private String jumlah;
    private String tanggal;
    private String stokLama;
    private String stokBaru;
 
   
    private final Color HIJAU_TUA  = new Color(0, 128, 0);
    private final Color HIJAU_MUDA = new Color(232, 255, 232);
    private final Color ABU        = new Color(245, 245, 245);
    private final Color MERAH      = new Color(200, 0, 0);
    private final Color BIRU       = new Color(30, 100, 200);
    private final Color ORANGE     = new Color(220, 100, 0);
 
    public LaporanMasuk(Frame parent,
                        String jenis,
                        String idMasuk, String idBarang, String idSupplier,
                        String jumlah, String tanggal,
                        String stokLama, String stokBaru) {
        super(parent, "Laporan Transaksi Barang Masuk", true);
        this.jenis      = jenis;
        this.idMasuk    = idMasuk;
        this.idBarang   = idBarang;
        this.idSupplier = idSupplier;
        this.jumlah     = jumlah;
        this.tanggal    = tanggal;
        this.stokLama   = stokLama;
        this.stokBaru   = stokBaru;
        buildUI();
        setSize(560, 620);
        setLocationRelativeTo(parent);
        setResizable(false);
    }
 
    private void buildUI() {
        setLayout(new BorderLayout(0, 0));
        getContentPane().setBackground(Color.WHITE);
        
     JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HIJAU_TUA);
        header.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));
 
        JLabel lblJudul = new JLabel("LAPORAN TRANSAKSI BARANG MASUK");
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblJudul.setForeground(Color.WHITE);
 
        JLabel lblSub = new JLabel("Sistem Gudang — Warehouse Management");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblSub.setForeground(new Color(200, 255, 200));
 
        JPanel judulPanel = new JPanel(new GridLayout(2, 1));
        judulPanel.setOpaque(false);
        judulPanel.add(lblJudul);
        judulPanel.add(lblSub);
        header.add(judulPanel, BorderLayout.CENTER);
        
         // Badge jenis aksi
        JLabel badge = new JLabel(jenis, SwingConstants.CENTER);
        badge.setFont(new Font("Segoe UI", Font.BOLD, 13));
        badge.setOpaque(true);
        badge.setBorder(BorderFactory.createEmptyBorder(6, 16, 6, 16));
        badge.setForeground(Color.WHITE);
        switch (jenis) {
            case "TAMBAH": badge.setBackground(BIRU);   break;
            case "UBAH":   badge.setBackground(ORANGE); break;
            case "HAPUS":  badge.setBackground(MERAH);  break;
            default:       badge.setBackground(HIJAU_TUA);
        }
        header.add(badge, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);
 
        // ── BODY ─────────────────────────────────────────────────
        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBackground(Color.WHITE);
        body.setBorder(BorderFactory.createEmptyBorder(20, 24, 10, 24));
 
        // Waktu cetak
        String waktu = new SimpleDateFormat("dd MMMM yyyy, HH:mm:ss").format(new Date());
        JLabel lblWaktu = new JLabel("Dicetak pada: " + waktu);
        lblWaktu.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        lblWaktu.setForeground(Color.GRAY);
        lblWaktu.setAlignmentX(Component.LEFT_ALIGNMENT);
        body.add(lblWaktu);
        body.add(Box.createVerticalStrut(16));
 
        // Tabel detail transaksi
        String[] kolom = {"Keterangan", "Detail"};
        Object[][] data = {
            {"ID Transaksi Masuk", idMasuk},
            {"ID Barang",          idBarang},
            {"ID Supplier",        idSupplier},
            {"Jumlah Masuk",       jumlah + " unit"},
            {"Tanggal Transaksi",  tanggal},
            {"Stok Sebelum",       stokLama + " unit"},
            {"Stok Sesudah",       stokBaru + " unit"},
            {"Jenis Aksi",         jenis},
        };
 
        JTable tbl = new JTable(data, kolom) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tbl.setRowHeight(32);
        tbl.setShowGrid(true);
        tbl.setGridColor(new Color(220, 220, 220));
        tbl.getColumnModel().getColumn(0).setPreferredWidth(180);
        tbl.getColumnModel().getColumn(1).setPreferredWidth(250);
 
        // Warnai baris stok agar mudah dibaca
        tbl.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val,
                    boolean sel, boolean foc, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, val, sel, foc, row, col);
                c.setFont(new Font("Segoe UI", col == 0 ? Font.BOLD : Font.PLAIN, 13));
                if (col == 0) c.setBackground(HIJAU_MUDA);
                else          c.setBackground(Color.WHITE);
                if (row == 5 || row == 6) c.setBackground(new Color(255, 255, 220)); // stok rows
                if (sel) c.setBackground(new Color(180, 230, 180));
                return c;
            }
        });
 
        JTableHeader th = tbl.getTableHeader();
        th.setFont(new Font("Segoe UI", Font.BOLD, 13));
        th.setBackground(HIJAU_TUA);
        th.setForeground(Color.WHITE);
        th.setPreferredSize(new Dimension(0, 36));
 
        JScrollPane scroll = new JScrollPane(tbl);
        scroll.setAlignmentX(Component.LEFT_ALIGNMENT);
        scroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, 300));
        scroll.setBorder(new LineBorder(new Color(180, 220, 180), 1));
        body.add(scroll);
        body.add(Box.createVerticalStrut(16));
 
        // Kotak info perubahan stok
        JPanel stokPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        stokPanel.setBackground(new Color(240, 255, 240));
        stokPanel.setBorder(new CompoundBorder(
            new LineBorder(HIJAU_TUA, 1, true),
            BorderFactory.createEmptyBorder(6, 10, 6, 10)));
        stokPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        stokPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
 
        JLabel lblStok = new JLabel("📦  Perubahan Stok:   " + stokLama + "  →  " + stokBaru + " unit");
        lblStok.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblStok.setForeground(HIJAU_TUA);
        stokPanel.add(lblStok);
        body.add(stokPanel);
 
        add(body, BorderLayout.CENTER);
 
        // ── FOOTER / TOMBOL ──────────────────────────────────────
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 12));
        footer.setBackground(ABU);
        footer.setBorder(new MatteBorder(1, 0, 0, 0, new Color(200, 200, 200)));
 
        // Tombol Print
        JButton btnPrint = buatTombol("🖨  Print", HIJAU_TUA, Color.WHITE);
        btnPrint.addActionListener(e -> doPrint());
 
        // Tombol Simpan PDF (petunjuk)
        JButton btnPDF = buatTombol("💾  Simpan PDF", BIRU, Color.WHITE);
        btnPDF.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                "Cara simpan PDF:\n1. Klik tombol Print\n2. Pilih printer 'Microsoft Print to PDF'\n3. Klik Print → pilih lokasi simpan",
                "Simpan sebagai PDF", JOptionPane.INFORMATION_MESSAGE);
        });
 
        // Tombol Tutup (X)
        JButton btnTutup = buatTombol("✕  Tutup", new Color(180, 0, 0), Color.WHITE);
        btnTutup.addActionListener(e -> dispose());
 
        footer.add(btnPrint);
        footer.add(btnPDF);
        footer.add(btnTutup);
        add(footer, BorderLayout.SOUTH);
 
        // Tombol X di pojok kanan atas menutup dialog
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }
 
    private JButton buatTombol(String teks, Color bg, Color fg) {
        JButton btn = new JButton(teks);
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);
        return btn;
    }
 
    private void doPrint() {
        PrinterJob pj = PrinterJob.getPrinterJob();
        pj.setJobName("Laporan Barang Masuk - " + idMasuk);
        pj.setPrintable((graphics, pageFormat, pageIndex) -> {
            if (pageIndex > 0) return Printable.NO_SUCH_PAGE;
            Graphics2D g2 = (Graphics2D) graphics;
            g2.translate(pageFormat.getImageableX(), pageFormat.getImageableY());
            double scaleX = pageFormat.getImageableWidth()  / getWidth();
            double scaleY = pageFormat.getImageableHeight() / getHeight();
            double scale  = Math.min(scaleX, scaleY);
            g2.scale(scale, scale);
            getContentPane().printAll(g2);
            return Printable.PAGE_EXISTS;
        });
        if (pj.printDialog()) {
            try { pj.print(); }
            catch (PrinterException ex) {
                JOptionPane.showMessageDialog(this, "Gagal mencetak: " + ex.getMessage());
            }
        }
    }
    
}
