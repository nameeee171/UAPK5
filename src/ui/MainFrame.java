package ui;

import java.awt.*;
import java.io.IOException;
import javax.swing.*;
import service.PesananService;

public class MainFrame extends JFrame {
    private final CardLayout kartu = new CardLayout();
    private final JPanel isi = new JPanel(kartu);
    private final DashboardPanel dashboard;
    private final DaftarPanel daftar;
    private final FormPanel form;
    private final LaporanPanel laporan;

    public MainFrame() throws IOException {
        super("Pemesanan Kartu SIM Perdana");
        PesananService service = new PesananService("data/pesanan.csv");
        dashboard = new DashboardPanel(service);
        form = new FormPanel(service, () -> buka("daftar"));
        daftar = new DaftarPanel(service, p -> { form.isi(p); tampil("form"); });
        laporan = new LaporanPanel(service);
        isi.add(dashboard, "dashboard");
        isi.add(daftar, "daftar");
        isi.add(form, "form");
        isi.add(laporan, "laporan");

        JPanel menu = new JPanel(new GridLayout(1, 4, 8, 0));
        menu.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        menu.add(Gaya.tombol("⌂ Dashboard", () -> buka("dashboard")));
        menu.add(Gaya.tombol("☰ Daftar Pesanan", () -> buka("daftar")));
        menu.add(Gaya.tombol("+ Pesanan Baru", () -> { form.isi(null); tampil("form"); }));
        menu.add(Gaya.tombol("▤ Laporan", () -> buka("laporan")));
        add(menu, BorderLayout.NORTH);
        add(isi);
        setSize(900, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        buka("dashboard");
    }

    private void buka(String nama) {
        dashboard.muat();
        daftar.muat();
        laporan.muat();
        tampil(nama);
    }

    private void tampil(String nama) { kartu.show(isi, nama); }
}
