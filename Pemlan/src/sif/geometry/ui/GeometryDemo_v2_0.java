package sif.geometry.ui;

import java.util.Scanner;
import sif.geometry.generalshapes.Circle;
import sif.geometry.generalshapes.Rectangle;

public class GeometryDemo_v2_0 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Geometry Demo v2.0");
        System.out.println("by Devita Adhani Yumna Musti");
        System.out.println("======================\n");
        System.out.println("Pilih salah satu bangun geometri berikut:");
        System.out.println("1. Lingkaran");
        System.out.println("2. Persegi panjang");
        System.out.print("Pilihan: ");
        
        int pilih = scanner.nextInt();
        
        if (pilih == 1) {
            // Konstruktor berargumen
            System.out.println("\nDimensi lingkaran");
            System.out.println("-----------------");
            System.out.print("Masukkan radius (m): ");
            double radius = scanner.nextDouble();

            Circle circle2 = new Circle(radius);

            System.out.printf("Radius   : %.2f m%n", circle2.getJariJari());
            System.out.printf("Luas     : %.2f m2%n", circle2.getLuas());
            System.out.printf("Keliling : %.2f m%n", circle2.getKeliling());
            
        } else if (pilih == 2) {
                // Konstruktor berargumen
            System.out.println("\nDimensi persegi panjang");
            System.out.println("-----------------------");
            System.out.print("Masukkan panjang (m): ");
            double panjangin = scanner.nextDouble();
            System.out.print("Masukkan lebar (m): ");
            double lebarin = scanner.nextDouble();
            
            Rectangle rectangle2 = new Rectangle(panjangin, lebarin);

            System.out.printf("Panjang  : %.2f m%n", rectangle2.getPanjang());
            System.out.printf("Lebar    : %.2f m%n", rectangle2.getLebar());
            System.out.printf("Luas     : %.2f m2%n", rectangle2.getLuas());
            System.out.printf("Keliling : %.2f m%n", rectangle2.getKeliling());
        }
                scanner.close();
    }
    }
