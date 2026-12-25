import java.util.Scanner;

public class UcVeDordeBolunenOrtalama {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Bir sayı giriniz: ");
        int n = input.nextInt();
        int toplam = 0, adet = 0;
        for (int i = 12; i <= n; i += 12) {
            toplam += i;
            adet++;
        }
        System.out.println(adet == 0 ? "3 ve 4'e tam bölünen sayı yok." : "Ortalama: " + (double) toplam / adet);
    }
}
