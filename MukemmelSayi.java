import java.util.Scanner;

public class MukemmelSayi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Bir sayı giriniz: ");
        int n = input.nextInt();
        int toplam = 0;
        for (int i = 1; i <= n / 2; i++) if (n % i == 0) toplam += i;
        System.out.println(n + (n > 1 && toplam == n ? " Mükemmel sayıdır." : " Mükemmel sayı değildir."));
    }
}
