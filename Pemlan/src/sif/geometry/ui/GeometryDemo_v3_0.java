package sif.geometry.ui;

import java.util.Scanner;
import sif.geometry.generalshapes.Circle;
import sif.geometry.generalshapes.Rectangle;

public class GeometryDemo_v3_0 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Geometry Demo v3.0");
        System.out.println("by Devita Adhani Yumna Musti");
        System.out.println("============================\n");
        System.out.println("Pilih salah satu bangun geometri:");
        System.out.println("1. Lingkaran");
        System.out.println("2. Persegi Panjang");
        System.out.print("Pilihan: ");

        int pilih = scanner.nextInt();

        if (pilih == 1) {
        
            System.out.println("\nDimensi Lingkaran");
            System.out.println("-----------------");
            System.out.print("Masukkan radius (m): ");
            double radius = scanner.nextDouble();

            Circle circle = new Circle(radius);

            System.out.printf("Radius   : %.2f m%n", circle.getJariJari());
            System.out.printf("Luas     : %.2f m2%n", circle.getLuas());
            System.out.printf("Keliling : %.2f m%n", circle.getKeliling());

        } else if (pilih == 2) {

            System.out.println("\nDimensi Persegi Panjang");
            System.out.println("-----------------------");
            System.out.print("Masukkan panjang (m): ");
            double panjang = scanner.nextDouble();
            System.out.print("Masukkan lebar (m): ");
            double lebar = scanner.nextDouble();

            Rectangle rectangle = new Rectangle(panjang, lebar);

            System.out.printf("Panjang  : %.2f m%n", rectangle.getPanjang());
            System.out.printf("Lebar    : %.2f m%n", rectangle.getLebar());
            System.out.printf("Luas     : %.2f m2%n", rectangle.getLuas());
            System.out.printf("Keliling : %.2f m%n", rectangle.getKeliling());

        } else {
            
            System.out.println("Pilihan tidak valid!");
        }

        scanner.close();
    }
}