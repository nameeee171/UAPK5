package model;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/** Satu data pesanan kartu SIM perdana. */
public class Pesanan {
    private static final String PEMISAH = ";";

    private final String id;
    private String nama;
    private String nik;
    private String provider;
    private String nomor;
    private int harga;
    private LocalDate tanggal;
    private String status;

    public Pesanan(String id, String nama, String nik, String provider,
                   String nomor, int harga, LocalDate tanggal, String status) {
        this.id = wajibDiisi(id, "ID");
        if (!this.id.matches("P\\d{3,}")) {
            throw new IllegalArgumentException("Format ID salah: " + this.id);
        }
        setNama(nama);
        setNik(nik);
        setProvider(provider);
        setNomor(nomor);
        setHarga(harga);
        setTanggal(tanggal);
        setStatus(status);
    }

    private static String wajibDiisi(String nilai, String label) {
        if (nilai == null || nilai.trim().isEmpty()) {
            throw new IllegalArgumentException(label + " wajib diisi.");
        }
        // Karakter ini akan merusak susunan baris di file CSV
        if (nilai.contains(PEMISAH) || nilai.contains("\n") || nilai.contains("\r")) {
            throw new IllegalArgumentException(label + " tidak boleh berisi ; atau baris baru.");
        }
        return nilai.trim();
    }

    public String getId() { return id; }
    public String getNama() { return nama; }
    public String getNik() { return nik; }
    public String getProvider() { return provider; }
    public String getNomor() { return nomor; }
    public int getHarga() { return harga; }
    public LocalDate getTanggal() { return tanggal; }
    public String getStatus() { return status; }

    public void setNama(String nama) {
        this.nama = wajibDiisi(nama, "Nama");
    }

    public void setNik(String nik) {
        String bersih = wajibDiisi(nik, "NIK");
        if (!bersih.matches("\\d{16}")) {
            throw new IllegalArgumentException("NIK harus 16 digit angka.");
        }
        this.nik = bersih;
    }

    public void setProvider(String provider) {
        this.provider = wajibDiisi(provider, "Provider");
    }

    public void setNomor(String nomor) {
        String bersih = wajibDiisi(nomor, "Nomor");
        if (!bersih.matches("08\\d{8,11}")) {
            throw new IllegalArgumentException("Nomor harus diawali 08 dan terdiri dari 10-13 digit.");
        }
        this.nomor = bersih;
    }

    public void setHarga(int harga) {
        if (harga <= 0) {
            throw new IllegalArgumentException("Harga harus lebih dari 0.");
        }
        this.harga = harga;
    }

    public void setTanggal(LocalDate tanggal) {
        if (tanggal == null) {
            throw new IllegalArgumentException("Tanggal wajib diisi.");
        }
        this.tanggal = tanggal;
    }

    public void setStatus(String status) {
        this.status = wajibDiisi(status, "Status");
    }

    /** Mengubah objek menjadi satu baris CSV. */
    public String keCsv() {
        return String.join(PEMISAH, id, nama, nik, provider, nomor,
                String.valueOf(harga), tanggal.toString(), status);
    }

    /** Membuat objek dari satu baris CSV. */
    public static Pesanan dariCsv(String baris) {
        String[] data = baris.split(PEMISAH, -1);
        if (data.length != 8) {
            throw new IllegalArgumentException("Jumlah kolom tidak sesuai: " + baris);
        }
        try {
            return new Pesanan(data[0], data[1], data[2], data[3], data[4],
                    Integer.parseInt(data[5]), LocalDate.parse(data[6]), data[7]);
        } catch (NumberFormatException | DateTimeParseException e) {
            throw new IllegalArgumentException("Data rusak: " + baris, e);
        }
    }
}
