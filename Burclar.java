import java.util.Scanner;

public class Burclar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Doğduğunuz ay (1-12): ");
        int ay = input.nextInt();
        System.out.print("Doğduğunuz gün: ");
        int gun = input.nextInt();
        String[] burclar = {"Oğlak", "Kova", "Balık", "Koç", "Boğa", "İkizler", "Yengeç", "Aslan", "Başak", "Terazi", "Akrep", "Yay"};
        int[] baslangic = {22, 20, 21, 21, 22, 23, 23, 23, 23, 23, 22, 22};
        if (ay < 1 || ay > 12 || gun < 1 || gun > 31) {
            System.out.println("Hatalı tarih girdiniz.");
            return;
        }
        int sira = gun >= baslangic[ay - 1] ? ay % 12 : ay - 1;
        System.out.println("Burcunuz: " + burclar[sira]);
    }
}
