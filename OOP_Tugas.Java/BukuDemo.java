class Buku {
    String judul;
    String pengarang;
    String penerbit;
    int tahun;

    public Buku(String judul, String pengarang, String penerbit, int tahun) {
        this.judul = judul;
        this.pengarang = pengarang;
        this.penerbit = penerbit;
        this.tahun = tahun;
    }

    void cetakBuku() {
        System.out.println(judul + ", " + pengarang + ", " + penerbit + ", " + tahun);
    }
}

public class BukuDemo {
    public static void main(String[] args) {
        Buku buku1 = new Buku("Pemrograman Berbasis Objek dengan Java", "Indrajani", "Elexmedia Komputindo", 2007);
        Buku buku2 = new Buku("Dasar Pemrograman Java", "Abdul Kadir", "Andi Offset", 2004);
        buku1.cetakBuku();
        buku2.cetakBuku();
    }
}