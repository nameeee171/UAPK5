package ui;

import java.awt.*;
import javax.swing.*;
import model.Pesanan;
import service.PesananService;

class LaporanPanel extends JPanel {
    private final PesananService service;
    private final JTextArea teks = new JTextArea();

    LaporanPanel(PesananService service) {
        this.service = service;
        setLayout(new BorderLayout());
        JPanel p = Gaya.halaman("Laporan dan Riwayat");
        teks.setEditable(false);
        teks.setFont(new Font("Monospaced", Font.PLAIN, 13));
        p.add(new JScrollPane(teks));
        add(p);
    }

    void muat() {
        StringBuilder s = new StringBuilder();
        long total = 0;
        for (Pesanan p : service.cari("", "Tanggal")) {
            s.append(String.format("%s  %s  %-20s %-10s Rp%,d  %s%n", p.getTanggal(), p.getId(),
                    p.getNama(), p.getProvider(), p.getHarga(), p.getStatus()));
            if (p.getStatus().equals("Selesai")) total += p.getHarga();
        }
        teks.setText(String.format("Jumlah pesanan : %d%nPendapatan (Selesai) : Rp%,d%n%n%s",
                service.semua().size(), total, s));
    }
}
