import java.util.Scanner;

public class HesapMakinesiSwitch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Birinci sayı: ");
        double a = input.nextDouble();
        System.out.print("İkinci sayı: ");
        double b = input.nextDouble();
        System.out.print("1-Toplama 2-Çıkarma 3-Çarpma 4-Bölme. Seçiminiz: ");
        switch (input.nextInt()) {
            case 1:
                System.out.println("Toplam: " + (a + b));
                break;
            case 2:
                System.out.println("Fark: " + (a - b));
                break;
            case 3:
                System.out.println("Çarpım: " + (a * b));
                break;
            case 4:
                System.out.println(b == 0 ? "Bir sayı 0'a bölünemez." : "Bölüm: " + (a / b));
                break;
            default:
                System.out.println("Geçersiz seçim.");
        }
    }
}
