package ui;

import javax.swing.*;
import service.PesananService;

class DashboardPanel extends JPanel {
    private final PesananService service;
    private final JLabel info = new JLabel("", SwingConstants.CENTER);

    DashboardPanel(PesananService service) {
        this.service = service;
        setLayout(new java.awt.BorderLayout());
        JPanel p = Gaya.halaman("Selamat Datang");
        p.add(info);
        add(p);
    }

    void muat() {
        info.setText("<html><center><h1>" + service.semua().size()
                + " pesanan</h1>Gunakan menu di atas untuk mengelola pesanan.</center></html>");
    }
}
