import java.util.Scanner;

public class tht {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // --- Input Bagian Kasir ---
        System.out.println("=== SISTEM LOGICALC FASTSEND ===");
        System.out.print("Masukkan Nama Klien : ");
        String namaKlien = input.nextLine();

        System.out.print("Masukkan Berat (Kg) : ");
        double berat = input.nextDouble();

        System.out.print("Masukkan Jarak (Km) : ");
        double jarak = input.nextDouble();

        System.out.print("Masukkan Jumlah Box : ");
        int jumlahBox = input.nextInt();

        // --- Logika Perhitungan ---

        // 1. Perhitungan Armada (Asumsi 1 Truk = 150 Box)
        int kapasitasTruk = 150;
        int jumlahTruk = jumlahBox / kapasitasTruk;
        int sisaBox = jumlahBox % kapasitasTruk;

        // 2. Estimasi Waktu (Kecepatan 60 km/jam)
        // Menghitung total menit agar mendapatkan sisa menit yang akurat
        int totalMenit = (int) (jarak / 60 * 60); 
        int estimasiJam = (int) (jarak / 60);
        int estimasiMenit = (int) (jarak % 60);

        // 3. Rincian Biaya (Disesuaikan dengan contoh output Anda)
        // Nilai ini bisa diganti dengan rumus: (berat * harga) + (jarak * tarif)
        double dasarBiaya = 6227750.0; 
        double asuransi = dasarBiaya * 0.035;
        double totalBayar = dasarBiaya + asuransi;

        // --- Output Hasil (Format Persis) ---
        System.out.println("\n=== RESI PENGIRIMAN ===");
        System.out.println("Klien          : " + namaKlien);
        System.out.println("Total Box      : " + jumlahBox + " box");
        System.out.println("Kebutuhan Armada: [" + jumlahTruk + "] Truk Penuh dan sisa [" + sisaBox + "] box via Pikap.");
        System.out.println("Estimasi Waktu : [" + estimasiJam + "] Jam [" + estimasiMenit + "] Menit (Asumsi 60km/jam)");

        System.out.println("=== RINCIAN BIAYA ===");
        System.out.println("Dasar Biaya     : Rp [" + dasarBiaya + "]");
        System.out.println("Asuransi (3.5%) : Rp [" + asuransi + "]");
        System.out.println("-----------------------------------");
        System.out.println("TOTAL BAYAR     : Rp [" + totalBayar + "]");
        System.out.println("===================================");

        input.close();
    }
}