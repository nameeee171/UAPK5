package ui;

import java.awt.*;
import javax.swing.*;
import model.Pesanan;
import service.PesananService;

class DashboardPanel extends JPanel {
    private final PesananService service;
    private final JLabel total = new JLabel();
    private final JLabel selesai = new JLabel();
    private final JLabel pendapatan = new JLabel();

    DashboardPanel(PesananService service) {
        this.service = service;
        setLayout(new BorderLayout());
        JPanel p = Gaya.halaman("Selamat Datang di Toko SIM Perdana");
        JPanel baris = new JPanel(new GridLayout(1, 3, 16, 0));
        baris.setOpaque(false);
        baris.add(kartu("Total Pesanan", total, new Color(37, 99, 235)));
        baris.add(kartu("Pesanan Selesai", selesai, new Color(22, 163, 74)));
        baris.add(kartu("Pendapatan", pendapatan, new Color(234, 88, 12)));
        JPanel wadah = new JPanel(new BorderLayout());
        wadah.setOpaque(false);
        wadah.add(baris, BorderLayout.NORTH);
        p.add(wadah);
        add(p);
    }

    private JPanel kartu(String judul, JLabel angka, Color warna) {
        JPanel k = new JPanel(new GridLayout(2, 1));
        k.setBackground(warna);
        k.setBorder(BorderFactory.createEmptyBorder(24, 20, 24, 20));
        JLabel nama = new JLabel(judul);
        nama.setForeground(Color.WHITE);
        angka.setForeground(Color.WHITE);
        angka.setFont(new Font("SansSerif", Font.BOLD, 28));
        k.add(nama);
        k.add(angka);
        return k;
    }

    void muat() {
        int jumlahSelesai = 0;
        long uang = 0;
        for (Pesanan x : service.semua()) {
            if (x.getStatus().equals("Selesai")) {
                jumlahSelesai++;
                uang += x.getHarga();
            }
        }
        total.setText(String.valueOf(service.semua().size()));
        selesai.setText(String.valueOf(jumlahSelesai));
        pendapatan.setText(String.format("Rp%,d", uang));
    }
}