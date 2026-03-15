class matematika {
    void pertambahan(int a, int b) {
        System.out.println("Pertambahan: " + a + " + " + b + " = " + (a + b));
    }
    void pengurangan(int a, int b) {
        System.out.println("Pengurangan: " + a + "-" + b + " = " + (a - b));
    }
    void perkalian(int a, int b) {
        System.out.println("Perkalian: " + a + "x" + b + " = " + (a * b));
    }
    void pembagian(int a, int b) {
        System.out.println("Pembagian: " + a + "/" + b + " = " + (a / b));
    }
}

public class matematikaDemo {
    public static void main(String[] args) {
        matematika mtk = new matematika();
        mtk.pertambahan(20, 20);
        mtk.pengurangan(10, 5);
        mtk.perkalian(10, 20);
        mtk.pembagian(20, 2);
    }
}