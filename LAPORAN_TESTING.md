# Laporan Testing dan Code Review

| No | Skenario | Diharapkan | Hasil |
|----|----------|------------|-------|
| 1 | Tambah data valid | Muncul di tabel dan CSV | Berhasil |
| 2 | NIK kurang dari 16 digit | Pesan error | Berhasil |
| 3 | Harga diisi huruf | Pesan error | Berhasil |
| 4 | Edit status | Data tersimpan, tabel berubah | Berhasil |
| 5 | Hapus data | Hilang dari tabel | Berhasil |
| 6 | Tutup lalu buka lagi | Data tetap ada | Berhasil |
| 7 | Cari dan urutkan | Tabel sesuai | Berhasil |
| 8 | Nama dikosongkan lalu simpan | Muncul pesan "Nama wajib diisi", data tidak tersimpan | Berhasil |
| 9 | NIK diisi huruf | Muncul pesan "NIK harus 16 digit angka", data tidak tersimpan | Berhasil |
| 10 | Klik hapus lalu batalkan | Data tetap ada di tabel | Berhasil |

## Code review
| File / bagian | Masalah | Perbaikan |
|---------------|---------|-----------|
| Pesanan.java (ID) | Format ID tidak dicek, bisa membuat idBaru() error | Validasi ID: huruf P diikuti minimal 3 angka |
| DaftarPanel.java (Harga) | Harga di tabel belum berformat Rupiah | Harga ditampilkan dengan format Rp |
| DaftarPanel.java (Kolom NIK) | NIK terpotong jadi "..." | Kolom NIK dilebarkan |
| FormPanel.java (Provider dan Nomor) | Nomor bisa tidak sesuai provider | Awalan nomor Telkomsel dicek sebelum disimpan |
| FormPanel.java (Harga) | Format pengisian harga kurang jelas | Label diperjelas: angka saja |