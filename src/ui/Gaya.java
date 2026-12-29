package ui;

import java.awt.*;
import javax.swing.*;

/** Warna dan komponen yang dipakai bersama. */
class Gaya {
    static final Color BIRU = new Color(13, 148, 136); // warna utama (toska)
    static final Color LATAR = new Color(240, 253, 250);

    static JButton tombol(String teks, Runnable aksi) {
        JButton b = new JButton(teks);
        b.setBackground(BIRU);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("SansSerif", Font.BOLD, 14));
        b.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setFocusPainted(false);
        b.addActionListener(e -> aksi.run());
        return b;
    }

    static JPanel halaman(String judul) {
        JPanel p = new JPanel(new BorderLayout(12, 12));
        p.setBackground(LATAR);
        p.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel l = new JLabel(judul);
        l.setFont(new Font("SansSerif", Font.BOLD, 24));
        l.setForeground(BIRU);
        p.add(l, BorderLayout.NORTH);
        return p;
    }
}