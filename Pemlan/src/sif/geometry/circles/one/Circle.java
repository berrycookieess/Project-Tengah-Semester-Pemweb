package sif.geometry.circles.one;
public class Circle {
    private String idPengguna;
    private double jariJari;

    //konstruktor tidak berargument
    public Circle() {
        this.idPengguna = "";
        this.jariJari = 0.0;
    }

    //konstruktor dengan argument
    public Circle(String idPengguna, double jariJari) {
        this.idPengguna = idPengguna;
        this.jariJari = jariJari;
    }

    public double getJariJari() {
        return jariJari;
    }
    public String getidPengguna() {
        return idPengguna;
    }

    public void setJariJari(double jariJari) {
        this.jariJari = jariJari;
    }
    public void setidPengguna(String idPengguna) {
        this.idPengguna = idPengguna;
    }

    public double getLuas() {
        return Math.PI * jariJari * jariJari;
    }

    public double getKeliling() {
        return 2 * Math.PI * jariJari;
    }
}
