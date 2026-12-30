/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package tampilan;
import java.awt.BorderLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;


/**
 *
 * @author ThinkPad
 */
public class dashboard extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(dashboard.class.getName());

    /**
     * Creates new form dashboard
     */
    public dashboard() {
        initComponents();
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);

    getContentPane().setLayout(new java.awt.BorderLayout());

    getContentPane().add(pn_navbar, java.awt.BorderLayout.NORTH);
    getContentPane().add(pn_sidebar, java.awt.BorderLayout.WEST);
    getContentPane().add(pn_content, java.awt.BorderLayout.CENTER);

    pn_sidebar.setPreferredSize(new java.awt.Dimension(250, 0));

    // ICON LOGO NAVBAR
    ImageIcon iconLogo = new ImageIcon(getClass().getResource("/img/duplex_house.png"));

    Image logoImg = iconLogo.getImage().getScaledInstance(
            50,
            50,
            Image.SCALE_SMOOTH
    );

    logo.setIcon(new ImageIcon(logoImg));

    ImageIcon iconBg = new ImageIcon(getClass().getResource("/img/bdgs1.jpg"));

    Image bgImg = iconBg.getImage().getScaledInstance(
            1200,
            550,
            Image.SCALE_SMOOTH
    );

    background.setIcon(new ImageIcon(bgImg));
    buildNavbar();
    execute();
    
    pn_utama.removeAll();
    pn_utama.add(new panel_logo(), BorderLayout.NORTH);
    pn_utama.add(background, BorderLayout.CENTER);
    pn_utama.repaint();
    pn_utama.revalidate();
}

    private void buildNavbar() {
    pn_navbar.removeAll();
    pn_navbar.setPreferredSize(new Dimension(0, 80));
    pn_navbar.setLayout(new BorderLayout());

    JPanel gradPanel = new JPanel(new GridBagLayout()) {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            GradientPaint gp = new GradientPaint(
                0, 0,          new Color(0, 100, 0),
                getWidth(), 0, new Color(0, 200, 80)
            );
            g2.setPaint(gp);
            g2.fillRect(0, 0, getWidth(), getHeight());

            g2.setColor(new Color(255, 215, 0, 180));
            g2.fillRect(0, getHeight() - 3, getWidth(), 3);
        }
    };

    GridBagConstraints gbc = new GridBagConstraints();

    // ── KIRI: Icon + Nama Gudang ──────────────────────────
    JPanel kiri = new JPanel();
    kiri.setLayout(new BoxLayout(kiri, BoxLayout.X_AXIS));
    kiri.setOpaque(false);
    kiri.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));

    JLabel iconGudang = new JLabel();
java.net.URL urlLogo = getClass().getResource("/img/logo_clas.png");
if (urlLogo != null) {
    Image logoImg = new ImageIcon(urlLogo).getImage().getScaledInstance(-1, 60, Image.SCALE_SMOOTH);
    iconGudang.setIcon(new ImageIcon(logoImg));
}

    JPanel namaPanel = new JPanel();
    namaPanel.setLayout(new BoxLayout(namaPanel, BoxLayout.Y_AXIS));
    namaPanel.setOpaque(false);
    namaPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));

    JLabel lblNama = new JLabel("GEMILANG JAYO PRATAMA");
    lblNama.setFont(new Font("Segoe UI", Font.BOLD, 20));
    lblNama.setForeground(Color.WHITE);

    JLabel lblSub = new JLabel("Warehouse Management System");
    lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 11));
    lblSub.setForeground(new Color(200, 255, 200));

    namaPanel.add(lblNama);
    namaPanel.add(lblSub);

    kiri.add(iconGudang);
    kiri.add(namaPanel);

    gbc.gridx = 0; gbc.gridy = 0;
    gbc.weightx = 1.0;
    gbc.anchor = GridBagConstraints.WEST;
    gradPanel.add(kiri, gbc);
        JLabel lblUser = new JLabel(akun.sesi.nama.isEmpty() ? "" : akun.sesi.nama + "  |  " + akun.sesi.jabatan);
    lblUser.setFont(new Font("Segoe UI", Font.BOLD, 13));
    lblUser.setForeground(Color.WHITE);
    gbc.gridx = 1;
    gbc.weightx = 0;
    gbc.anchor = GridBagConstraints.EAST;
    gbc.insets = new java.awt.Insets(0, 0, 0, 24);
    gradPanel.add(lblUser, gbc);

    pn_navbar.add(gradPanel, BorderLayout.CENTER);
    pn_navbar.revalidate();
    pn_navbar.repaint();
}
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pn_navbar = new javax.swing.JPanel();
        logo = new javax.swing.JLabel();
        pn_sidebar = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        pn_menu = new javax.swing.JPanel();
        pn_content = new javax.swing.JPanel();
        pn_utama = new javax.swing.JPanel();
        background = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        pn_navbar.setBackground(new java.awt.Color(0, 204, 0));
        pn_navbar.setPreferredSize(new java.awt.Dimension(626, 70));

        javax.swing.GroupLayout pn_navbarLayout = new javax.swing.GroupLayout(pn_navbar);
        pn_navbar.setLayout(pn_navbarLayout);
        pn_navbarLayout.setHorizontalGroup(
            pn_navbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_navbarLayout.createSequentialGroup()
                .addGap(64, 64, 64)
                .addComponent(logo, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(660, Short.MAX_VALUE))
        );
        pn_navbarLayout.setVerticalGroup(
            pn_navbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_navbarLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(logo, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(33, Short.MAX_VALUE))
        );

        pn_sidebar.setBackground(new java.awt.Color(255, 255, 255));
        pn_sidebar.setPreferredSize(new java.awt.Dimension(180, 347));
        pn_sidebar.setRequestFocusEnabled(false);

        jScrollPane1.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane1.setBorder(null);

        pn_menu.setBackground(new java.awt.Color(255, 255, 255));
        pn_menu.setLayout(new javax.swing.BoxLayout(pn_menu, javax.swing.BoxLayout.Y_AXIS));
        jScrollPane1.setViewportView(pn_menu);

        javax.swing.GroupLayout pn_sidebarLayout = new javax.swing.GroupLayout(pn_sidebar);
        pn_sidebar.setLayout(pn_sidebarLayout);
        pn_sidebarLayout.setHorizontalGroup(
            pn_sidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
        );
        pn_sidebarLayout.setVerticalGroup(
            pn_sidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 353, Short.MAX_VALUE)
        );

        pn_content.setBackground(new java.awt.Color(255, 255, 255));
        pn_content.setLayout(new java.awt.BorderLayout());

        pn_utama.setBackground(new java.awt.Color(255, 255, 255));
        pn_utama.setLayout(new java.awt.BorderLayout());

        background.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/bdgs1.jpg"))); // NOI18N
        pn_utama.add(background, java.awt.BorderLayout.CENTER);

        pn_content.add(pn_utama, java.awt.BorderLayout.CENTER);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addComponent(pn_sidebar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(pn_navbar, javax.swing.GroupLayout.PREFERRED_SIZE, 777, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pn_content, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pn_navbar, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pn_sidebar, javax.swing.GroupLayout.PREFERRED_SIZE, 353, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pn_content, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        setSize(new java.awt.Dimension(793, 432));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
     // TODO add your handling code here:
    }//GEN-LAST:event_formWindowOpened

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new dashboard().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel background;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel logo;
    private javax.swing.JPanel pn_content;
    private javax.swing.JPanel pn_menu;
    private javax.swing.JPanel pn_navbar;
    private javax.swing.JPanel pn_sidebar;
    private javax.swing.JPanel pn_utama;
    // End of variables declaration//GEN-END:variables

    private void execute() {
        
    ImageIcon iconHome      = iconDariEmoji("⌂", 22);   // Home
ImageIcon iconMaster    = iconDariEmoji("▤", 22);   // Master
ImageIcon iconBarang    = iconDariEmoji("▣", 20);   // Barang
ImageIcon iconSupplier  = iconDariEmoji("⛟", 20);   // Supplier
ImageIcon iconKategori  = iconDariEmoji("▦", 20);   // Kategori
ImageIcon iconTransaksi = iconDariEmoji("⇄", 22);   // Transaksi
ImageIcon iconMasuk     = iconDariEmoji("↓", 20);   // Transaksi Masuk
ImageIcon iconKeluar    = iconDariEmoji("↑", 20);   // Transaksi Keluar
ImageIcon iconReport    = iconDariEmoji("▥", 22);   // Report
ImageIcon iconLogout    = iconDariEmoji("⏻", 22);   // Logout
ImageIcon iconKaryawan = iconDariEmoji("👥", 20);

    menuItem masBarang1 = new menuItem(null, true, iconBarang, "Barang", new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
         pn_utama.removeAll();
         pn_utama.add(new tblbarang(), BorderLayout.CENTER);
         pn_utama.repaint();
         pn_utama.revalidate(); 
        }
    });

    menuItem masBarang2 = new menuItem(null, true, iconSupplier, "Supplier", new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
           pn_utama.removeAll();
         pn_utama.add(new tblsupplier(), BorderLayout.CENTER);
         pn_utama.repaint();
         pn_utama.revalidate(); 
        }
    });
    menuItem masBarang3 = new menuItem(null, true, iconKategori, "Kategori", new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
          pn_utama.removeAll();
         pn_utama.add(new tblkategori(), BorderLayout.CENTER);
         pn_utama.repaint();
         pn_utama.revalidate();   
        }
    });
    menuItem masBarang4 = new menuItem(null, true, iconKaryawan, "Karyawan", new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
          pn_utama.removeAll();
         pn_utama.add(new tblkaryawan2(), BorderLayout.CENTER);
         pn_utama.repaint();
         pn_utama.revalidate();   
        }
    });
    menuItem masBarang5 = new menuItem(null, true, iconKaryawan, "Pelanggan", new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
          pn_utama.removeAll();
         pn_utama.add(new tblpelanggan(), BorderLayout.CENTER);
         pn_utama.repaint();
         pn_utama.revalidate();   
        }
    });

    menuItem transaksi1 = new menuItem(null, true, iconMasuk, "Transaksi Masuk", new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
          pn_utama.removeAll();
         pn_utama.add(new tblbrgmsk(), BorderLayout.CENTER);
         pn_utama.repaint();
         pn_utama.revalidate();
        }
    });
        menuItem transaksi3 = new menuItem(null, true, iconKeluar, "Penjualan", new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            transaksipenjualan form = new transaksipenjualan();
            form.setLocationRelativeTo(null);
            form.setVisible(true);
        }
    });
        
    menuItem report1 = new menuItem(null, true, iconReport, "Stok Barang", new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        pn_utama.removeAll();
        pn_utama.add(new LaporanStokBarang(), BorderLayout.CENTER);
        pn_utama.repaint();
        pn_utama.revalidate();
    }
});

    menuItem reportMasuk = new menuItem(null, true, iconMasuk, "Laporan Masuk", new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        pn_utama.removeAll();
        pn_utama.add(new LaporanTransaksiMasuk(), BorderLayout.CENTER);
        pn_utama.repaint();
        pn_utama.revalidate();
    }
});

menuItem reportKeluar = new menuItem(null, true, iconKeluar, "Laporan Transaksi", new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        pn_utama.removeAll();
        pn_utama.add(new LaporanDaftarTransaksi(), BorderLayout.CENTER);
        pn_utama.repaint();
        pn_utama.revalidate();
    }
});
    menuItem reportHabis = new menuItem(null, true, iconReport, "Stok Habis", new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        pn_utama.removeAll();
        pn_utama.add(new LaporanStokHabis(), BorderLayout.CENTER);
        pn_utama.repaint();
        pn_utama.revalidate();
    }
});
    menuItem menuHome = new menuItem(iconHome, false, null, "Home", new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
       pn_utama.removeAll();
       pn_utama.add(new panel_logo(), BorderLayout.NORTH);  
       pn_utama.add(background, BorderLayout.CENTER);
       pn_utama.repaint();
       pn_utama.revalidate();
    }
});

    menuItem menuLogout = new menuItem(iconLogout, false, null, "Logout", new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            int konfirmasi = javax.swing.JOptionPane.showConfirmDialog(
                null,
                "Apakah Anda yakin ingin logout?",
                "Konfirmasi Logout",
                javax.swing.JOptionPane.YES_NO_OPTION,
                javax.swing.JOptionPane.QUESTION_MESSAGE
            );
            if (konfirmasi == javax.swing.JOptionPane.YES_OPTION) {
                dashboard.this.dispose();
                new akun.login().setVisible(true);
            }
        }
    });

        String jabatan = akun.sesi.jabatan;
    menuItem menuMaster;
    menuItem menuTransaksi;
    menuItem menuReport;

    if (jabatan.equalsIgnoreCase("Kasir")) {
        menuMaster    = new menuItem(iconMaster, false, null, "Master", null, masBarang5);
        menuTransaksi = new menuItem(iconTransaksi, false, null, "Transaksi", null, transaksi3);
        menuReport    = new menuItem(iconReport, false, null, "Report", null, reportKeluar);
    } else if (jabatan.equalsIgnoreCase("Admin Gudang")) {
        menuMaster    = new menuItem(iconMaster, false, null, "Master", null, masBarang1, masBarang2, masBarang3);
        menuTransaksi = new menuItem(iconTransaksi, false, null, "Transaksi", null, transaksi1);
        menuReport    = new menuItem(iconReport, false, null, "Report", null, report1, reportMasuk, reportHabis);
    } else {
        menuMaster    = new menuItem(iconMaster, false, null, "Master", null, masBarang1, masBarang2, masBarang3, masBarang4, masBarang5);
        menuTransaksi = new menuItem(iconTransaksi, false, null, "Transaksi", null, transaksi1, transaksi3);
        menuReport    = new menuItem(iconReport, false, null, "Report", null, report1, reportMasuk, reportKeluar, reportHabis);
    }

    addMenu(menuHome, menuMaster, menuTransaksi, menuReport, menuLogout);
}

    private ImageIcon iconDariEmoji(String simbol, int ukuran) {
    int size = 32;
    java.awt.image.BufferedImage img = new java.awt.image.BufferedImage(
        size, size, java.awt.image.BufferedImage.TYPE_INT_ARGB);
    Graphics2D g2 = img.createGraphics();
    g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
    g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
    g2.setFont(new Font("Segoe UI Symbol", Font.BOLD, ukuran));
    g2.setColor(new Color(0, 120, 0)); // warna hijau tema

    java.awt.FontMetrics fm = g2.getFontMetrics();
    int x = (size - fm.stringWidth(simbol)) / 2;
    int y = (size - fm.getHeight()) / 2 + fm.getAscent();

    g2.drawString(simbol, x, y);
    g2.dispose();
    return new ImageIcon(img);
}
    
    private void addMenu(menuItem...menu){
            for (int i= 0;i <menu.length; i++){
                pn_menu.add(menu[i]);
                ArrayList<menuItem> subMenu = menu[i].getSubMenu();
                    for (menuItem m : subMenu){
                        addMenu(m);
            }
            }
            pn_menu.revalidate();
            pn_menu.repaint();
    }
}

