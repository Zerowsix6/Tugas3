# Aplikasi Pemesanan Tiket Konser Sederhana

Aplikasi konsol sederhana berbasis Java untuk memproses pemesanan tiket dari daftar konser yang sudah ditentukan. Program ini dirancang dengan metode yang terpisah (modular) untuk memudahkan *debugging* dan pemeliharaan (*refactoring*).

## Fitur Utama

1.  **Daftar Konser**: Menampilkan daftar konser yang tersedia beserta harganya.
2.  **Validasi Input**: Memastikan pilihan konser dan jumlah tiket yang dimasukkan pengguna berada dalam batas yang valid.
3.  **Perhitungan Total**: Menghitung total harga berdasarkan harga satuan dan jumlah tiket.
4.  **Ringkasan Pemesanan**: Menampilkan rincian pemesanan yang telah dilakukan.

## Struktur Data

Data konser dan harga disimpan sebagai *konstanta* (`final`) di dalam kelas `Main` untuk menjamin data tidak berubah selama program berjalan.

| Variabel | Tipe | Deskripsi |
| :--- | :--- | :--- |
| `KONSER` | `String[]` | Daftar nama konser. |
| `HARGA` | `int[]` | Daftar harga yang berkorespondensi dengan `KONSER`. |

## Cara Menjalankan

1.  Pastikan Anda memiliki **Java Development Kit (JDK)** terinstal di sistem Anda.
2.  Simpan kode di atas sebagai `Main.java`.
3.  Kompilasi kode menggunakan *command line*:
    ```bash
    javac Main.java
    ```
4.  Jalankan program:
    ```bash
    java Main
    ```

## Alur Program (Class: `Main`)

| Metode | Deskripsi |
| :--- | :--- |
| `main(String[] args)` | Titik masuk utama. Memulai alur program. |
| `tampilkanDaftarKonser()` | Menampilkan seluruh daftar konser dan harganya. |
| `prosesPemesanan()` | Metode pengendali yang mengurutkan proses input, perhitungan, dan output. |
| `ambilPilihanKonser(Scanner)` | **Input & Validasi Pilihan**. Meminta dan memvalidasi pilihan konser (1-based). |
| `ambilJumlahTiket(Scanner)` | **Input & Validasi Jumlah**. Meminta dan memvalidasi jumlah tiket (> 0). |
| `hitungTotal(int, int)` | **Perhitungan**. Menghitung total harga (`Harga * Jumlah`). |
| `tampilkanRingkasan(int, int, int)` | **Output**. Menampilkan rincian akhir pemesanan. |

