import java.util.Scanner;

public class CiftVeDorduKatiToplam {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int toplam = 0;
        while (true) {
            System.out.print("Sayı giriniz (tek sayı girince biter): ");
            int sayi = input.nextInt();
            if (sayi % 2 != 0) break;
            if (sayi % 4 == 0) toplam += sayi;
        }
        System.out.println("Çift ve 4'ün katı olan sayıların toplamı: " + toplam);
    }
}
