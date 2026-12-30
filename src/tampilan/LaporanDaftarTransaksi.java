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
 * Halaman dashboard: daftar transaksi penjualan yang sudah selesai (PJ0001 dan seterusnya).
 * Bisa difilter per bulan, per tahun, atau semua data.
 */
public class LaporanDaftarTransaksi extends javax.swing.JPanel {

    private static final String SEMUA_TAHUN = "Semua tahun";
    private static final String[] BULAN = {
        "Semua bulan", "Januari", "Februari", "Maret", "April", "Mei", "Juni",
        "Juli", "Agustus", "September", "Oktober", "November", "Desember"
    };

    private final Connection conn = new koneksi1().connect();
    private DefaultTableModel tabmode;
    private JTable tbl;
    private JLabel lblJumlah, lblTotal;
    private JComboBox<String> cbBulan, cbTahun;
    private boolean memuat = false;

    // rentang yang sedang ditampilkan (dipakai juga saat cetak)
    private String tglAwal = "2000-01-01";
    private String tglAkhir = "2999-12-31";
    private String periode = "Semua data";

    private final Color HIJAU_TUA  = new Color(0, 100, 0);
    private final Color HIJAU_MUDA = new Color(232, 255, 232);
    private final Color ABU        = new Color(245, 245, 245);
    private final Color BIRU       = new Color(30, 100, 200);

    private final DecimalFormat fmtRupiah = new DecimalFormat("'Rp' #,##0",
            new DecimalFormatSymbols(new Locale("id", "ID")));
    private final SimpleDateFormat fmtTgl = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    public LaporanDaftarTransaksi() {
        buildUI();
        isiFilter();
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

        JLabel lblJudul = new JLabel("DAFTAR TRANSAKSI PENJUALAN");
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblJudul.setForeground(Color.WHITE);

        JLabel lblSub = new JLabel("Transaksi yang sudah selesai, diurutkan dari nomor nota terkecil");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSub.setForeground(new Color(200, 255, 200));

        judulPanel.add(lblJudul);
        judulPanel.add(lblSub);
        header.add(judulPanel, BorderLayout.WEST);

        JLabel iconReport = new JLabel("\uD83E\uDDFE");
        iconReport.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 34));
        header.add(iconReport, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // ── BODY ─────────────────────────────────────────────────
        JPanel body = new JPanel(new BorderLayout(0, 12));
        body.setBackground(Color.WHITE);
        body.setBorder(BorderFactory.createEmptyBorder(16, 20, 8, 20));

        JPanel atas = new JPanel();
        atas.setLayout(new BoxLayout(atas, BoxLayout.Y_AXIS));
        atas.setOpaque(false);

        // Filter periode
        JPanel filter = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        filter.setOpaque(false);
        filter.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblPeriode = new JLabel("Periode:");
        lblPeriode.setFont(new Font("Segoe UI", Font.BOLD, 13));

        cbBulan = new JComboBox<>(BULAN);
        cbTahun = new JComboBox<>();

        cbBulan.addActionListener(e -> { if (!memuat) loadData(); });
        cbTahun.addActionListener(e -> {
            if (memuat) return;
            sesuaikanBulan();
            loadData();
        });

        filter.add(lblPeriode);
        filter.add(cbBulan);
        filter.add(cbTahun);

        // Kartu ringkasan
        JPanel ringkasan = new JPanel(new GridLayout(1, 2, 12, 0));
        ringkasan.setOpaque(false);
        ringkasan.setAlignmentX(Component.LEFT_ALIGNMENT);

        lblJumlah = new JLabel("0");
        lblTotal  = new JLabel("Rp 0");
        ringkasan.add(buatKartu("Jumlah Transaksi", lblJumlah, HIJAU_TUA));
        ringkasan.add(buatKartu("Total Penjualan", lblTotal, BIRU));

        atas.add(filter);
        atas.add(Box.createVerticalStrut(10));
        atas.add(ringkasan);
        body.add(atas, BorderLayout.NORTH);

        // Tabel
        String[] kolom = {"No. Nota", "Tanggal", "Pelanggan", "Kasir", "Total", "Bayar", "Kembali"};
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
                setHorizontalAlignment(col >= 4 ? SwingConstants.RIGHT : SwingConstants.LEFT);
                if (sel) {
                    c.setBackground(new Color(180, 230, 180));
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

        JButton btnNota = buatTombol("\uD83E\uDDFE  Cetak Ulang Nota", new Color(150, 90, 0));
        btnNota.addActionListener(e -> cetakNota());

        footer.add(btnRefresh);
        footer.add(btnPrint);
        footer.add(btnNota);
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

    // ── Filter periode ─────────────────────────────────────────
    /** Isi pilihan tahun dari data penjualan; bawaan = bulan dan tahun sekarang. */
    private void isiFilter() {
        memuat = true;
        cbTahun.removeAllItems();
        cbTahun.addItem(SEMUA_TAHUN);

        int sekarang = java.time.Year.now().getValue();
        java.util.TreeSet<Integer> tahun = new java.util.TreeSet<>(java.util.Collections.reverseOrder());
        tahun.add(sekarang);
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT DISTINCT YEAR(tanggal) FROM penjualan")) {
            while (rs.next()) {
                tahun.add(rs.getInt(1));
            }
        } catch (SQLException e) {
            // pilihan tahun tetap berisi tahun sekarang
        }
        for (Integer t : tahun) {
            cbTahun.addItem(String.valueOf(t));
        }
        cbTahun.setSelectedItem(String.valueOf(sekarang));
        cbBulan.setSelectedIndex(java.time.LocalDate.now().getMonthValue());
        memuat = false;
    }

    private void sesuaikanBulan() {
        boolean semua = SEMUA_TAHUN.equals(cbTahun.getSelectedItem());
        if (semua) {
            cbBulan.setSelectedIndex(0);
        }
        cbBulan.setEnabled(!semua);
    }

    private void hitungRentang() {
        Object pilih = cbTahun.getSelectedItem();
        if (pilih == null || SEMUA_TAHUN.equals(pilih.toString())) {
            tglAwal = "2000-01-01";
            tglAkhir = "2999-12-31";
            periode = "Semua data";
            return;
        }
        int tahun = Integer.parseInt(pilih.toString());
        int bulan = cbBulan.getSelectedIndex();
        if (bulan == 0) {
            tglAwal = tahun + "-01-01";
            tglAkhir = tahun + "-12-31";
            periode = "Tahun " + tahun;
        } else {
            java.time.LocalDate awal = java.time.LocalDate.of(tahun, bulan, 1);
            java.time.LocalDate akhir = awal.withDayOfMonth(awal.lengthOfMonth());
            tglAwal = awal.toString();
            tglAkhir = akhir.toString();
            periode = BULAN[bulan] + " " + tahun;
        }
    }

    // ── Data ───────────────────────────────────────────────────
    private void loadData() {
        hitungRentang();
        tabmode.setRowCount(0);
        long total = 0;

        String sql = "SELECT p.id_penjualan, p.tanggal, IFNULL(pl.nama_pelanggan, 'Umum') AS pelanggan, "
                   + "IFNULL(k.nama_karyawan, '-') AS kasir, p.total, p.bayar, p.kembali "
                   + "FROM penjualan p "
                   + "LEFT JOIN pelanggan pl ON pl.id_pelanggan = p.id_pelanggan "
                   + "LEFT JOIN karyawan k ON k.id_karyawan = p.id_karyawan "
                   + "WHERE DATE(p.tanggal) BETWEEN ? AND ? "
                   + "ORDER BY p.id_penjualan";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tglAwal);
            ps.setString(2, tglAkhir);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Timestamp waktu = rs.getTimestamp("tanggal");
                    tabmode.addRow(new Object[]{
                        rs.getString("id_penjualan"),
                        waktu == null ? "-" : fmtTgl.format(waktu),
                        rs.getString("pelanggan"),
                        rs.getString("kasir"),
                        fmtRupiah.format(rs.getLong("total")),
                        fmtRupiah.format(rs.getLong("bayar")),
                        fmtRupiah.format(rs.getLong("kembali"))
                    });
                    total += rs.getLong("total");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }

        lblJumlah.setText(String.valueOf(tabmode.getRowCount()));
        lblTotal.setText(fmtRupiah.format(total));
    }

    // ── Cetak lewat JasperReports ──────────────────────────────
    /** Mencetak daftar transaksi sesuai periode yang sedang dipilih. */
    public void cetakLaporan() {
        try {
            java.util.logging.Logger.getLogger("net.sf.jasperreports")
                .setLevel(java.util.logging.Level.SEVERE);

            HashMap<String, Object> parameter = new HashMap<>();
            parameter.put("TGL_AWAL", tglAwal);
            parameter.put("TGL_AKHIR", tglAkhir);
            parameter.put("PERIODE", periode);

            JasperPrint print = JasperFillManager.fillReport(
                getClass().getResourceAsStream("/tampilan/LaporanDaftarTransaksi.jasper"), parameter, conn);
            JasperViewer.viewReport(print, false);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal cetak laporan: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Mencetak ulang nota untuk baris yang dipilih. */
    public void cetakNota() {
        int bar = tbl.getSelectedRow();
        if (bar < 0) {
            JOptionPane.showMessageDialog(this, "Pilih satu transaksi di tabel dulu!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            java.util.logging.Logger.getLogger("net.sf.jasperreports")
                .setLevel(java.util.logging.Level.SEVERE);

            HashMap<String, Object> parameter = new HashMap<>();
            parameter.put("NOMOR_NOTA", tbl.getValueAt(bar, 0).toString());
            java.net.URL logo = getClass().getResource("/img/logo_clas.jpeg");
            if (logo != null) {
                parameter.put("LOGO_PATH", logo.toString());
            }

            JasperPrint print = JasperFillManager.fillReport(
                getClass().getResourceAsStream("/tampilan/NotaPenjualan.jasper"), parameter, conn);
            JasperViewer.viewReport(print, false);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal mencetak nota: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
