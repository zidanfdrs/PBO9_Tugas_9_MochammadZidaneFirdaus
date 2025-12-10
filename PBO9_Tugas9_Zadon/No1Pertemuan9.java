package no1pertemuan9;
class Hewan {
    String jenisKaki;

    public void tampilkanMacam() {
        System.out.println("Macam-macam hewan:");
        System.out.println("- hewan berkaki dua");
        System.out.println("- hewan berkaki enam");
        System.out.println("- hewan berkaki empat");
        System.out.println("- hewan berkaki delapan");
        System.out.println("Contoh hewan:");
    }
}

class DetailHewan extends Hewan {
    public void tampilkanContoh() {
        System.out.println("- hewan berkaki dua: kangguru, ayam, bebek, dll");
        System.out.println("- hewan berkaki enam: capung, nyamuk, kupu-kupu, dll");
        System.out.println("- hewan berkaki empat: kucing, anjing, kuda, dll");
        System.out.println("- hewan berkaki delapan: kepiting, belalang, laba-laba, dll");
    }
}
public class No1Pertemuan9 {

    public static void main(String[] args) {
        DetailHewan infoHewan = new DetailHewan();
        infoHewan.tampilkanMacam();
        infoHewan.tampilkanContoh();
    }
    
}
