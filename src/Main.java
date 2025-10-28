import java.util.Scanner;
private static final double BIAYA_LAYANAN_RATE = 0.05; // 5%
public class Main{

    // (1) Gunakan konstanta final agar data tidak dapat diubah sembarangan
    private static final String[] KONSER = {"Coldplay", "Taylor Swift", "NCT Dream"};
    private static final int[] HARGA = {1500000, 2000000, 1200000};

    public static void main(String[] args) {
        tampilkanDaftarKonser();
        prosesPemesanan();
    }

    // (2) Pisahkan logika tampilkan daftar konser
    private static void tampilkanDaftarKonser() {
        System.out.println("=== Daftar Konser ===");
        for (int i = 0; i < KONSER.length; i++) {
            System.out.printf("%d. %s - Rp%,d%n", (i + 1), KONSER[i], HARGA[i]);
        }
    }

    // (3) Buat metode khusus untuk pemesanan
    private static void prosesPemesanan() {
        Scanner input = new Scanner(System.in);

        int pilihan = ambilPilihanKonser(input);
        int jumlah = ambilJumlahTiket(input);

        int total = hitungTotal(pilihan, jumlah);

        tampilkanRingkasan(pilihan, jumlah, total);
    }

    // (4) Tambahkan validasi input agar pilihan tidak keluar dari batas
    private static int ambilPilihanKonser(Scanner input) {
        int pilihan;
        do {
            System.out.print("Pilih konser (1-" + KONSER.length + "): ");
            pilihan = input.nextInt();
        } while (pilihan < 1 || pilihan > KONSER.length);
        return pilihan;
    }

    // (5) Pisahkan input jumlah tiket agar mudah diuji
    private static int ambilJumlahTiket(Scanner input) {
        int jumlah;
        do {
            System.out.print("Jumlah tiket: ");
            jumlah = input.nextInt();
        } while (jumlah <= 0);
        return jumlah;
    }

    // (6) Buat metode untuk menghitung total harga
    private static int hitungTotal(int pilihan, int jumlah) {
    int hargaSatuan = HARGA[pilihan - 1];
    int subTotal = hargaSatuan * jumlah;

    // Hitung Biaya Layanan
    double biayaLayanan = subTotal * BIAYA_LAYANAN_RATE;

    // Total Akhir = SubTotal + Biaya Layanan (dibulatkan)
    return subTotal + (int) biayaLayanan;
}

    // (7) Pisahkan tampilan output ringkasan agar lebih rapi
    private static void tampilkanRingkasan(int pilihan, int jumlah, int total) {
        System.out.println("\n=== Rincian Pemesanan ===");
        System.out.println("Konser   : " + KONSER[pilihan - 1]);
        System.out.println("Jumlah   : " + jumlah + " tiket");
        System.out.printf("Total    : Rp%,d%n", total);
        System.out.println("Terima kasih telah membeli tiket!");
    }
}
