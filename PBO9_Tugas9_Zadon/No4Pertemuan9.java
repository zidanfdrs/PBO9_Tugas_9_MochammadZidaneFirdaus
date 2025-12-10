package no4pertemuan9;
class Hewan {
    String nama;
    void makan() {
        System.out.println(nama + " sedang makan...");
    }
}
class Kucing extends Hewan {
    String display() {
        return "Nama hewan ini adalah: " + this.nama;
    }
}
public class No4Pertemuan9 {

 
    public static void main(String[] args) {
    Kucing kucingSaya = new Kucing();
        kucingSaya.nama = "Meow";
        kucingSaya.makan();
        System.out.println(kucingSaya.display());
    }
    
}