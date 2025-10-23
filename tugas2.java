import java.util.Scanner;
public class tugas2 {
     public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        
        int jenis, durasi, total =0, tarifMobil = 3000, tarifMotor = 2000;
        System.out.println("==============================================");
        System.out.println("Total Pembayaran Parkir");
        System.out.println("==============================================");

        do{
            System.out.print("Masukkan Jenis Kendaraan (1. Mobil 2. Motor, 0= Keluar) : ");
        jenis = sc.nextInt();
        if (jenis == 1  || jenis == 2){
            System.out.print("Masukkan Durasi Parkir (perjam ) : ");
            durasi = sc.nextInt();

          
            if (durasi > 5) {
                    total += 12500;
                    System.out.println("Total Pembayaran Parkir dengan tarif maksimal 5 jam adalah Rp " + total);
            } else {
            if (jenis == 1){
                total = tarifMobil * durasi;
                System.out.println("Total Pembayaran Parkir Mobil selama " + durasi + " jam adalah Rp " + total);
            } else {
                total = tarifMotor * durasi;
                System.out.println("Total Pembayaran Parkir Motor selama " + durasi + " jam adalah Rp " + total);
            }
        }
        } else if (jenis != 0){
            System.out.println("Terima kasih telah menggunakan layanan parkir kami.");
            System.out.println("Total Pembayaran Parkir Anda adalah Rp " + total);
        }
        
        } while (jenis != 0);


        System.out.println("\n====================================");
        System.out.println("Program Selesai");
        System.out.println("Total : Rp " + total);
        sc.close();
        }
       
    }



