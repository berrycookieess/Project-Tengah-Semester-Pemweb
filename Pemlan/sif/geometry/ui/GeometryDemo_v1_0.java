package sif.geometry.ui;

import java.util.Scanner;
import sif.geometry.generalshapes.Circle;
import sif.geometry.generalshapes.Rectangle;
import java.util.Scanner;

public class GeometryDemo_v1_0 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Geometry Demo v1.0");
        System.out.println("by Devita Adhani Yumna Musti");
        System.out.println("======================");
        System.out.println("Pilih salah satu bangun geometri berikut:");
        System.out.println("1. Lingkaran");
        System.out.println("2. Persegi panjang");
        System.out.print("Pilihan: ");
        
        int choice = scanner.nextInt();
        
        if (choice == 1) {
            // Konstruktor tidak berargumen
            Circle circle1 = new Circle();
            
            System.out.println("\nDimensi lingkaran");
            System.out.println("-----------------");
            System.out.print("Masukkan radius (m): ");
            double radius = scanner.nextDouble();
            
            circle1.setJariJari(radius);
            
            System.out.printf("Jari-jari: %.2f m%n", circle1.getJariJari());
            System.out.printf("Luas: %.2f m2%n", circle1.getArea());
            System.out.printf("Keliling: %.2f m%n", circle1.getCircumference());
            
        } else if (choice == 2) {
            Rectangle rectangle = new Rectangle(); // Konstruktor tidak berargumen
            
            System.out.println("\nDimensi persegi panjang");
            System.out.println("-----------------------");
            System.out.print("Masukkan panjang (m): ");
            double length = scanner.nextDouble();
            System.out.print("Masukkan lebar (m): ");
            double width = scanner.nextDouble();
            
            rectangle.setLength(length);
            rectangle.setWidth(width);
            
            System.out.printf("Panjang: %.2f m%n", rectangle.getLength());
            System.out.printf("Lebar: %.2f m%n", rectangle.getWidth());
            System.out.printf("Luas: %.2f m2%n", rectangle.getArea());
            System.out.printf("Keliling: %.2f m%n", rectangle.getPerimeter());
        }
        
        scanner.close();
    }
}