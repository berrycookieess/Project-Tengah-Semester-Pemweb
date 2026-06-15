package sif.geometry.generalshapes;

public class Circle extends Shape {
    private double jariJari;

    // Konstruktor tanpa parameter
    public Circle() {
        this.jariJari = 0.0;
    }

    // Konstruktor dengan parameter
    public Circle(double jariJari) {
        this.jariJari = jariJari;
    }

    // Setter dan Getter
    public void setJariJari(double jariJari) {
        this.jariJari = jariJari;
    }

    public double getJariJari() {
        return jariJari;
    }

    // Hitung luas
    @Override
    public double getLuas() {
        return Math.PI * jariJari * jariJari;
    }

    // Hitung keliling
    @Override
    public double getKeliling() {
        return 2 * Math.PI * jariJari;
    }
}
