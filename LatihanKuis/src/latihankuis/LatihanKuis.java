/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package latihankuis;
import java.util.Scanner;
/**
 *
 * @author Aliza Alfarisi
 */
public class LatihanKuis {

    static Tiket[] daftarTiket = new Tiket[100];
    static int jumlah = 0;

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        char lanjut = 'y';
        
        while(lanjut == 'y' || lanjut == 'Y'){
        try {
            System.out.println("--- input tiket ke-" + (jumlah + 1) + " ---");
            
            int jenis;
            
            System.out.print("Kode Booking (Awali 'TIX')    : ");
            String Kode = input.nextLine();

            System.out.print("Tanggal (DD/MM/YYYY)          : ");
            String tanggal = input.nextLine();

            System.out.print("Waktu Keberankatan            : ");
            String waktu = input.nextLine();

            System.out.print("Stasiun Tujuan                : ");
            String StaTujuan = input.nextLine();

            System.out.print("Harga Dasar (Rp)              : ");
            double harga = input.nextDouble();  

            System.out.print("Kelas (1=Eko,2=Eks,3=Lux)     : ");
            jenis = input.nextInt();
            input.nextLine(); 

            Jadwal jadwal = new Jadwal(tanggal, waktu, StaTujuan);

            Tiket tiket = null;

            switch (jenis) {
                case 1:
                    tiket = new Ekonomi(Kode, jadwal, harga);
                    break;

                case 2:
                    tiket = new Eksekutif(Kode, jadwal, harga);
                    break;

                case 3:
                    tiket = new Luxury(Kode, jadwal, harga);
                    break;

                default:
                    System.out.println("Jenis tiket tidak valid.");
                    return;
            }

            daftarTiket[jumlah++] = tiket;

            System.out.println("[INFO] Tiket berhasil diterbitkan");

        } catch (DataTiketInvalidException e) {
            System.out.println("Error : " + e.getMessage());
        }
            System.out.println("\nCetak tiket lain? (y/n) : ");
            lanjut = input.nextLine().charAt(0);
        } 
        
        System.out.println("\n==========================");
        System.out.println("    REKAPITULASI TIKET     ");
        System.out.println("==========================");

    for (int i = 0; i < jumlah; i++) {
    System.out.println("Kode Booking     : " + daftarTiket[i].getKode());
    System.out.println("Jadwal           : " + daftarTiket[i].getjadwal());
    System.out.println("Total Harga      : " + daftarTiket[i].hitung());

    if (daftarTiket[i] instanceof LayananEksklusif) {
        System.out.println("Fasilitas       : "
                + ((LayananEksklusif) daftarTiket[i]).getFasilitasTambahan());
    }
    System.out.println("--------------------------");
}
    System.out.println("Sesi loket diakhiri");
    }
}