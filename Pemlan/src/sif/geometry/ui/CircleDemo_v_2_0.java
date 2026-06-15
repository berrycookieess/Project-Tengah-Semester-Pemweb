package sif.geometry.ui;
import java.util.ArrayList;
import java.util.Scanner;
import sif.geometry.circles.one.Circle;
public class CircleDemo_v_2_0 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        ArrayList<Circle> daftarLingkaran = new ArrayList<>();

        System.out.println("Circle Demo v2.0");
        System.out.println("by Devita Adhani Yumna Musti");
        System.out.println("===============================\n");
        System.out.print("Ada berapa lingkaran yang akan dibuat? ");
        int jumlahLingkaran = scanner.nextInt();

        //Masukkan data untuk semua lingkaran sesuai jumlah
        for (int i = 1; i <= jumlahLingkaran; i++) {
            System.out.println("\nLingkaran " + i);
            System.out.print("Masukkan ID : ");
            String idPengguna = scanner.next();
            System.out.print("Masukkan radius (m) : " );
            double jariJari = scanner.nextDouble();

            Circle circle1 = new Circle(idPengguna, jariJari);
            daftarLingkaran.add(circle1);
        }

        //Output deskripsi semua lingkaran
        System.out.println("\nDeskripsi seluruh lingkaran");
        System.out.println("------------------------------\n");


        for (int i = 0; i < daftarLingkaran.size(); i++) {
            Circle circle1 = daftarLingkaran.get(i);
            System.out.println("Lingkaran ke-" + (i + 1));
            System.out.printf("ID              :  %s%n", circle1.getidPengguna());
            System.out.printf("Jari-jari       :  %.2f m%n", circle1.getJariJari());
            System.out.printf("Luas            :  %.2f m2%n", circle1.getLuas());
            System.out.printf("Keliling        :  %.2f m%n", circle1.getKeliling());
            System.out.println();
        }

        scanner.close();
    }
}
