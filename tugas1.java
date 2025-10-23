import java.util.Scanner;   
public class tugas1 {
    public static void main(String[] args) {
       Scanner sc = new Scanner (System.in);
       int hargaTiket = 50000, jumlahTiket = 0, totalTiketTerjual = 0;
        double totalPenjualan = 0.0, totalSebelumDiskon = 0.0, jumlahDiskon = 0.0, diskon = 0.0, hargaBayarSaatIni;

       System.out.println("==============================================");
       System.out.println("  PROGRAM PENGHITUNG PENJUALAN TIKET BIOSKOP  ");
       System.out.println("==============================================");

        do {
           System.out.print("Masukkan jumlah tiket  : ");
           jumlahTiket = sc.nextInt();
           
           if (jumlahTiket < 0) {
               System.out.println("Jumlah tiket tidak valid (tidak boleh negatif). Harap ulangi.");
           }

       
                if (jumlahTiket > 10) {
                    // Diskon 15% jika beli lebih dari 10 tiket
                    diskon = 0.15;
                    System.out.println("Mendapatkan diskon 15% (Pembelian > 10 tiket)!");
                } else if (jumlahTiket > 4) {
                    // Diskon 10% jika beli lebih dari 4 tiket
                    diskon = 0.10;
                    System.out.println("Mendapatkan diskon 10% (Pembelian > 4 tiket)!");
                }
        totalSebelumDiskon = jumlahTiket * hargaTiket;
        jumlahDiskon = totalSebelumDiskon * diskon;
        hargaBayarSaatIni = totalSebelumDiskon - jumlahDiskon;
        totalPenjualan = totalTiketTerjual += jumlahTiket;
        System.out.println("Total Penjualan: " + totalPenjualan);
        System.out.println("==============================================");

            System.out.println("----------------------------------------------");
            System.out.println("Harga per Tiket : Rp " + hargaTiket);
            System.out.println("Jumlah Tiket : " + jumlahTiket);
            System.out.println("Total Harga Sebelum Diskon : Rp " + totalSebelumDiskon);
            System.out.println("Diskon (" + (diskon * 100) + "%) : Rp " + jumlahDiskon);
            System.out.println("total harga bayar : Rp " + hargaBayarSaatIni);
            System.out.println("----------------------------------------------");

        System.out.println("\n========= REKAP PENJUALAN HARI INI =========");
        System.out.println("Total Tiket Terjual : " + totalTiketTerjual + " tiket");
        System.out.println("Total Harga Penjualan : Rp " +hargaBayarSaatIni);
        System.out.println("===================================================");
  } while (true); 


   
    }
  
}

