# Pemesanan Kartu SIM Perdana

Aplikasi desktop Java Swing untuk mencatat dan mengelola pesanan kartu SIM perdana. Data disimpan di file CSV.

## Kebutuhan
- JDK 11 atau lebih baru (cek dengan `java -version` dan `javac -version`)
- Git (untuk mengunduh proyek)
- IntelliJ IDEA (opsional)

## Cara menjalankan

Unduh proyek terlebih dahulu:

```bash
git clone https://github.com/nameeee171/UAPK5.git
cd UAPK5
```

Lalu pilih salah satu cara.

**Mac / Linux**
```bash
sh run.sh
```

**Windows:** klik dua kali `run.bat`.

**IntelliJ IDEA**
1. Pilih **File → Open**, lalu pilih folder `UAPK5`.
2. Atur JDK di **File → Project Structure → Project** bila belum ada.
3. Jika `src` belum ditandai sebagai sumber, klik kanan `src` → **Mark Directory as → Sources Root**.
4. Buka `src/Main.java`, lalu klik **Run**.

Jalankan dari folder proyek agar data terbaca dari `data/pesanan.csv`.

## Fitur

### Dashboard
Menampilkan total pesanan, jumlah pesanan selesai, dan pendapatan dari pesanan berstatus Selesai.

### Pesanan Baru
1. Klik **+ Pesanan Baru**.
2. Isi nama, NIK, provider, nomor, harga, dan status.
3. Klik **Simpan**. ID dibuat otomatis (P001, P002, dan seterusnya) dan tanggal diisi tanggal hari itu.

### Daftar Pesanan
- **Lihat:** semua pesanan tampil dalam tabel, harga berformat Rupiah.
- **Cari:** berdasarkan nama, nomor, atau provider.
- **Urutkan:** berdasarkan ID, nama, harga, atau tanggal.
- **Edit:** pilih satu baris, klik **Edit**, ubah data, lalu **Simpan**.
- **Hapus:** pilih satu baris, klik **Hapus**, lalu konfirmasi.

### Laporan
Menampilkan jumlah pesanan, pendapatan (status Selesai), dan riwayat pesanan urut tanggal.

## Aturan pengisian data

| Data | Aturan |
|------|--------|
| Nama | Wajib diisi |
| NIK | 16 digit angka |
| Provider | Telkomsel, Indosat, XL, Tri, atau Smartfren |
| Nomor | Diawali 08, 10–13 digit, tidak boleh sama dengan pesanan lain |
| Nomor Telkomsel | Diawali 0811, 0812, 0813, 0821, 0822, 0823, 0851, 0852, atau 0853 |
| Harga | Angka bulat lebih dari 0 |
| Status | Baru, Diproses, atau Selesai |

Data teks tidak boleh berisi tanda `;` karena dipakai sebagai pemisah CSV.

## Penyimpanan data
Data disimpan di `data/pesanan.csv` dan dibuat otomatis saat pertama kali menyimpan. Folder `data/` tidak ikut diunggah ke GitHub. Gunakan NIK palsu untuk percobaan.

## Struktur proyek

```
src/
├── Main.java          titik awal aplikasi
├── model/             Pesanan (data dan validasi)
├── service/           PesananService (CRUD, cari, urut), FileManager (CSV)
└── ui/                jendela, halaman, dan gaya tampilan
```