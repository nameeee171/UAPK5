package ui;

import java.awt.*;
import javax.swing.*;

/** Warna dan komponen yang dipakai bersama. */
class Gaya {
    static final Color BIRU = new Color(30, 64, 175);
    static final Color LATAR = new Color(241, 245, 249);

    static JButton tombol(String teks, Runnable aksi) {
        JButton b = new JButton(teks);
        b.setBackground(BIRU);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.addActionListener(e -> aksi.run());
        return b;
    }

    static JPanel halaman(String judul) {
        JPanel p = new JPanel(new BorderLayout(12, 12));
        p.setBackground(LATAR);
        p.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel l = new JLabel(judul);
        l.setFont(new Font("SansSerif", Font.BOLD, 22));
        l.setForeground(BIRU);
        p.add(l, BorderLayout.NORTH);
        return p;
    }
}
