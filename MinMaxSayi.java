import java.util.Scanner;

public class MinMaxSayi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Kaç tane sayı gireceksiniz: ");
        int n = input.nextInt();
        int enBuyuk = Integer.MIN_VALUE, enKucuk = Integer.MAX_VALUE;
        for (int i = 1; i <= n; i++) {
            System.out.print(i + ". Sayıyı giriniz: ");
            int sayi = input.nextInt();
            enBuyuk = Math.max(enBuyuk, sayi);
            enKucuk = Math.min(enKucuk, sayi);
        }
        System.out.println("En büyük sayı: " + enBuyuk);
        System.out.println("En küçük sayı: " + enKucuk);
    }
}
