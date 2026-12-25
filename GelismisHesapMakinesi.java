import java.util.Scanner;

public class GelismisHesapMakinesi {
    static final Scanner scan = new Scanner(System.in);

    static double oku(String mesaj) {
        System.out.print(mesaj);
        return scan.nextDouble();
    }

    static void toplama() { System.out.println("Sonuç: " + (oku("a: ") + oku("b: "))); }

    static void cikarma() { System.out.println("Sonuç: " + (oku("a: ") - oku("b: "))); }

    static void carpma() { System.out.println("Sonuç: " + oku("a: ") * oku("b: ")); }

    static void bolme() {
        double a = oku("a: "), b = oku("b: ");
        System.out.println(b == 0 ? "0'a bölünemez." : "Sonuç: " + a / b);
    }

    static void usAlma() { System.out.println("Sonuç: " + Math.pow(oku("Taban: "), oku("Üs: "))); }

    static void faktoriyel() {
        int n = (int) oku("n: ");
        long sonuc = 1;
        for (int i = 2; i <= n; i++) sonuc *= i;
        System.out.println("Sonuç: " + sonuc);
    }

    static void modAlma() {
        int a = (int) oku("Sayı: "), b = (int) oku("Mod: ");
        System.out.println(b == 0 ? "Mod 0 olamaz." : "Sonuç: " + a % b);
    }

    static void dikdortgen() {
        double en = oku("En: "), boy = oku("Boy: ");
        System.out.println("Alan: " + en * boy);
        System.out.println("Çevre: " + 2 * (en + boy));
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("1-Toplama 2-Çıkarma 3-Çarpma 4-Bölme 5-Üs 6-Faktöriyel 7-Mod 8-Dikdörtgen 0-Çıkış");
            switch ((int) oku("Seçiminiz: ")) {
                case 1: toplama(); break;
                case 2: cikarma(); break;
                case 3: carpma(); break;
                case 4: bolme(); break;
                case 5: usAlma(); break;
                case 6: faktoriyel(); break;
                case 7: modAlma(); break;
                case 8: dikdortgen(); break;
                case 0: return;
                default: System.out.println("Geçersiz seçim.");
            }
        }
    }
}
