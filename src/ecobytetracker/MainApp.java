package ecobytetracker;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Polimorfisme: Membuat Object dari Class & Subclass menggunakan Array
        FasilitasIT[] daftarFasilitas = new FasilitasIT[2];
        daftarFasilitas[0] = new FasilitasIT("Kantor Cabang Digital", 15.5);
        daftarFasilitas[1] = new PusatData("Server Cloud Utama", 45.0, 1.5);

        System.out.println("=== ECOBYTE TRACKER: MONITORING EMISI KARBON DIGITAL ===");
        
        // Loop untuk memproses setiap objek dalam array
        for (int i = 0; i < daftarFasilitas.length; i++) {
            System.out.println("\nMemproses Objek ke-" + (i + 1) + ": " + daftarFasilitas[i].getNamaFasilitas());
            boolean inputValid = false;
            double durasi = 0;

            // Error Handling (Mencegah input string/salah format pada angka)
            while (!inputValid) {
                try {
                    System.out.print("Masukkan durasi operasional fasilitas hari ini (dalam Jam): ");
                    durasi = Double.parseDouble(input.nextLine());
                    
                    if (durasi < 0) {
                        throw new IllegalArgumentException("Durasi tidak boleh bernilai negatif!");
                    }
                    inputValid = true; // Keluar dari loop jika berhasil
                } catch (NumberFormatException e) {
                    System.out.println("[ERROR] Input harus berupa angka desimal/bulat! Silakan coba lagi.");
                } catch (IllegalArgumentException e) {
                    System.out.println("[ERROR] " + e.getMessage());
                }
            }

            // Hitung emisi berbasis Polymorphism runtime
            double totalEmisi = daftarFasilitas[i].hitungEmisi(durasi);
            System.out.printf("Estimasi Emisi Karbon yang Dihasilkan: %.2f kg CO2\n", totalEmisi);

            // Seleksi / Kondisional untuk memberikan peringatan
            if (totalEmisi > 50.0) {
                System.out.println("⚠️ STATUS: Kritis! Emisi melebihi batas hijau harian perusahaan.");
            } else {
                System.out.println("✅ STATUS: Aman. Operasional masih dalam batas ramah lingkungan.");
            }
        }

        System.out.println("\n=======================================================");
        System.out.println("Program Selesai. Laporan siap diekspor ke dashboard!");
        input.close();
    }
}