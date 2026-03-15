class Mobil2 {
    String warna;
    int tahunProduksi;

    void hidupkanMobil() {
        System.out.println("Mobil hidup...");
    }
    void matikanMobil() {
        System.out.println("Mobil mati...");
    }
    void ubahGigi() {
        System.out.println("Gigi diubah...");
    }
}

public class MobilDemo2 {
    public static void main(String[] args) {
        Mobil2 mobilku = new Mobil2();
        mobilku.hidupkanMobil();
        mobilku.ubahGigi();
        mobilku.matikanMobil();
    }
}