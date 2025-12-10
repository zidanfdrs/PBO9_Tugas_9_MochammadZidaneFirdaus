package no3pertemuan9;
class Kubus {
    private double sisi;

    public Kubus(double sisi) {
        this.sisi = sisi;
    }
    public void setSisi(double sisi) {
        this.sisi = sisi;
    }
    public double getSisi() {
        return sisi;
    }
    public double hitungVolume() {
        return sisi * sisi * sisi;
    }
}

public class No3Pertemuan9 {
    public static void main(String[] args) {
        Kubus kotak = new Kubus(5.0);

        System.out.println("Sisi Kubus: " + kotak.getSisi());
        System.out.println("Volume Kubus: " + kotak.hitungVolume());
        
        kotak.setSisi(10.0);
        System.out.println("\nSetelah sisi diubah menjadi 10:");
        System.out.println("Volume Kubus: " + kotak.hitungVolume());
    }
    
}
