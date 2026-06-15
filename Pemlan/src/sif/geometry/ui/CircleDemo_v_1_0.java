package sif.geometry.ui;

import java.util.Scanner;
import sif.geometry.circles.circle;

public class CircleDemo_v_1_0 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Circle Demo v1.0");
        System.out.println("by Devita Adhani Yumna Musti\n");
        System.out.println("======================");

        System.out.println("Silakan isi dimensi sebuah lingkaran berikut:\n");

        System.out.print("Masukkan radius (m): ");
        double radius = input.nextDouble();

        circle circle = new circle();
        circle.setRadius(radius);

        System.out.println("Dimensi lingkaran\n");
        System.out.println("-----------------\n");
        System.out.println("Radius: " + circle.getRadius() + " m");
        System.out.printf("Luas: %.2f m2%n", circle.getLuas());
        System.out.printf("Keliling: %.2f m%n", circle.getKeliling());
        System.out.println("///////////////////////////////////////////////");
        input.close();
    }
}
