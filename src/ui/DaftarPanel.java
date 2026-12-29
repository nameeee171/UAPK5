package ui;

import java.awt.*;
import java.util.List;
import java.util.function.Consumer;
import javax.swing.*;
import javax.swing.event.*;
import javax.swing.table.DefaultTableModel;
import model.Pesanan;
import service.PesananService;

class DaftarPanel extends JPanel {
    private final PesananService service;
    private final JTextField cari = new JTextField(20);
    private final JComboBox<String> urut = new JComboBox<>(new String[]{"ID", "Nama", "Harga", "Tanggal"});
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Nama", "NIK", "Provider", "Nomor", "Harga", "Tanggal", "Status"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable tabel = new JTable(model);
    private List<Pesanan> tampil;

    DaftarPanel(PesananService service, Consumer<Pesanan> edit) {
        this.service = service;
        setLayout(new BorderLayout());
        JPanel p = Gaya.halaman("Daftar Pesanan");
        JPanel atas = new JPanel();
        atas.add(new JLabel("Cari:"));
        atas.add(cari);
        atas.add(new JLabel("Urutkan:"));
        atas.add(urut);
        JPanel tengah = new JPanel(new BorderLayout());
        tengah.add(atas, BorderLayout.NORTH);
        tengah.add(new JScrollPane(tabel));
        p.add(tengah);
        JPanel bawah = new JPanel();
        bawah.add(Gaya.tombol("Edit", () -> { Pesanan x = terpilih(); if (x != null) edit.accept(x); }));
        bawah.add(Gaya.tombol("Hapus", this::hapus));
        p.add(bawah, BorderLayout.SOUTH);
        add(p);
        tabel.setRowHeight(26);
        tabel.getColumnModel().getColumn(2).setPreferredWidth(160);
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        urut.addActionListener(e -> muat());
        cari.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { muat(); }
            public void removeUpdate(DocumentEvent e) { muat(); }
            public void changedUpdate(DocumentEvent e) { muat(); }
        });
    }

    void muat() {
        tampil = service.cari(cari.getText(), (String) urut.getSelectedItem());
        model.setRowCount(0);
        for (Pesanan p : tampil) {
            model.addRow(new Object[]{p.getId(), p.getNama(), p.getNik(), p.getProvider(),
                    p.getNomor(), String.format("Rp%,d", p.getHarga()), p.getTanggal(), p.getStatus()});
        }
    }

    private Pesanan terpilih() {
        int i = tabel.getSelectedRow();
        if (i < 0) {
            JOptionPane.showMessageDialog(this, "Pilih data dulu.");
            return null;
        }
        return tampil.get(i);
    }

    private void hapus() {
        Pesanan p = terpilih();
        if (p == null || JOptionPane.showConfirmDialog(this, "Hapus " + p.getId() + "?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
        try {
            service.hapus(p.getId());
            muat();
        } catch (java.io.IOException e) {
            JOptionPane.showMessageDialog(this, "Gagal menghapus: " + e.getMessage());
        }
    }
}
