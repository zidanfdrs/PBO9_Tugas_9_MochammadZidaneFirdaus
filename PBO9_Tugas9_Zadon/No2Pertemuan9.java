package no2pertemuan9;
class BangunDatar {
    protected double alas;
    protected double tinggi;

    public void setDimensi(double a, double t) {
        this.alas = a;
        this.tinggi = t;
    }
}

class Segitiga extends BangunDatar {
    public double hitungLuas() {
        return 0.5 * alas * tinggi;
    }

    public void tampilkanHasil() {
        System.out.println("=== Hitung Luas Segitiga ===");
        System.out.println("Alas   : " + alas);
        System.out.println("Tinggi : " + tinggi);
        System.out.println("Luas   : " + hitungLuas());
    }
}
public class No2Pertemuan9 {

    public static void main(String[] args) {
         Segitiga segitigaSaya = new Segitiga();
        segitigaSaya.setDimensi(10.0, 5.0);
        segitigaSaya.tampilkanHasil();
    }
    
}
