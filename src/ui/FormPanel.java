package ui;

import java.awt.*;
import java.io.IOException;
import java.time.LocalDate;
import javax.swing.*;
import model.Pesanan;
import service.PesananService;

class FormPanel extends JPanel {
    private final JTextField nama = new JTextField(), nik = new JTextField(),
            nomor = new JTextField(), harga = new JTextField();
    private final JComboBox<String> provider = new JComboBox<>(
            new String[]{"Telkomsel", "Indosat", "XL", "Tri", "Smartfren"});
    private final JComboBox<String> status = new JComboBox<>(new String[]{"Baru", "Diproses", "Selesai"});
    private final PesananService service;
    private String id;
    private LocalDate tanggal;

    FormPanel(PesananService service, Runnable selesai) {
        this.service = service;
        setLayout(new BorderLayout());
        JPanel p = Gaya.halaman("Form Pesanan");
        JPanel f = new JPanel(new GridLayout(0, 2, 10, 10));
        f.setOpaque(false);
        String[] label = {"Nama pemesan", "NIK (16 digit)", "Provider", "Nomor (08...)", "Harga (Rp, angka saja)", "Status"};
        JComponent[] input = {nama, nik, provider, nomor, harga, status};
        for (int i = 0; i < label.length; i++) {
            f.add(new JLabel(label[i]));
            f.add(input[i]);
        }
        JPanel wadah = new JPanel(new BorderLayout());
        wadah.setOpaque(false);
        wadah.add(f, BorderLayout.NORTH);
        p.add(wadah);
        p.add(Gaya.tombol("Simpan", () -> simpan(selesai)), BorderLayout.SOUTH);
        add(p);
    }

    /** null berarti pesanan baru. */
    void isi(Pesanan p) {
        id = p == null ? null : p.getId();
        tanggal = p == null ? LocalDate.now() : p.getTanggal();
        nama.setText(p == null ? "" : p.getNama());
        nik.setText(p == null ? "" : p.getNik());
        nomor.setText(p == null ? "" : p.getNomor());
        harga.setText(p == null ? "" : String.valueOf(p.getHarga()));
        provider.setSelectedItem(p == null ? "Telkomsel" : p.getProvider());
        status.setSelectedItem(p == null ? "Baru" : p.getStatus());
    }

    private void simpan(Runnable selesai) {
        try {
            if (provider.getSelectedItem().equals("Telkomsel")
                    && !nomor.getText().trim().matches("08(11|12|13|21|22|23|51|52|53)\\d+")) {
                throw new IllegalArgumentException("Nomor bukan nomor Telkomsel.");
            }
            service.simpan(new Pesanan(id == null ? service.idBaru() : id, nama.getText(), nik.getText(),
                    (String) provider.getSelectedItem(), nomor.getText(),
                    Integer.parseInt(harga.getText().trim()), tanggal, (String) status.getSelectedItem()));
            JOptionPane.showMessageDialog(this, "Data tersimpan.");
            selesai.run();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Harga harus berupa angka bulat.");
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan: " + e.getMessage());
        }
    }
}
