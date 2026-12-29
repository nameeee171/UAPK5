package service;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;
import model.Pesanan;

/** Operasi CRUD, pencarian, dan pengurutan. */
public class PesananService {
    private final FileManager file;
    private final List<Pesanan> data = new ArrayList<>();

    public PesananService(String path) throws IOException {
        file = new FileManager(path);
        for (String baris : file.baca()) {
            // Baris rusak menghentikan pemuatan agar data tidak tertimpa
            if (!baris.isBlank()) data.add(Pesanan.dariCsv(baris));
        }
    }

    public List<Pesanan> semua() { return new ArrayList<>(data); }

    public String idBaru() {
        int max = data.stream().mapToInt(p -> Integer.parseInt(p.getId().substring(1))).max().orElse(0);
        return String.format("P%03d", max + 1);
    }

    /** Menambah pesanan baru, atau mengubah jika ID sudah ada. */
    public void simpan(Pesanan baru) throws IOException {
        for (Pesanan p : data) {
            if (!p.getId().equals(baru.getId()) && p.getNomor().equals(baru.getNomor())) {
                throw new IllegalArgumentException("Nomor sudah dipesan.");
            }
        }
        List<Pesanan> salinan = semua();
        int i = 0;
        while (i < salinan.size() && !salinan.get(i).getId().equals(baru.getId())) i++;
        if (i < salinan.size()) salinan.set(i, baru); else salinan.add(baru);
        terapkan(salinan);
    }

    public void hapus(String id) throws IOException {
        List<Pesanan> salinan = semua();
        salinan.removeIf(p -> p.getId().equals(id));
        terapkan(salinan);
    }

    // File ditulis dulu; data di memori berubah hanya jika berhasil
    private void terapkan(List<Pesanan> salinan) throws IOException {
        file.tulis(salinan.stream().map(Pesanan::keCsv).collect(Collectors.toList()));
        data.clear();
        data.addAll(salinan);
    }

    public List<Pesanan> cari(String kata, String urut) {
        String k = kata.trim().toLowerCase();
        Comparator<Pesanan> c;
        switch (urut) {
            case "Nama": c = Comparator.comparing(Pesanan::getNama, String.CASE_INSENSITIVE_ORDER); break;
            case "Harga": c = Comparator.comparingInt(Pesanan::getHarga); break;
            case "Tanggal": c = Comparator.comparing(Pesanan::getTanggal); break;
            default: c = Comparator.comparing(Pesanan::getId);
        }
        return data.stream()
                .filter(p -> (p.getNama() + " " + p.getNomor() + " " + p.getProvider()).toLowerCase().contains(k))
                .sorted(c).collect(Collectors.toList());
    }
}
