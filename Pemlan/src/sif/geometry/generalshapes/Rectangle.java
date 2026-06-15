package sif.geometry.generalshapes;

public class Rectangle extends Shape {
    private double panjang;
    private double lebar;
    
    // Konstruktor tidak berargumen
    public Rectangle() {
        this.panjang = 0.0;
        this.lebar = 0.0;
    }
    
    // Konstruktor berargumen
    public Rectangle(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }
    
    // Setters
    public void setPanjang(double panjang) {
        this.panjang = panjang;
    }
    
    public void setLebar(double lebar) {
        this.lebar = lebar;
    }
    
    // Getters
    public double getPanjang() {
        return panjang;
    }
    
    public double getLebar() {
        return lebar;
    }
    
    // Method untuk menghitung luas
    @Override
    public double getLuas() {
        return panjang * lebar;
    }
    
    // Method untuk menghitung keliling
    @Override
    public double getKeliling() {
        return 2 * (panjang + lebar);
    }
}
