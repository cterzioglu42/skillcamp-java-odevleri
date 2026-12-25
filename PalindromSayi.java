import java.util.Scanner;

public class PalindromSayi {
    static boolean palindromMu(int sayi) {
        int ters = 0, gecici = sayi;
        while (gecici > 0) {
            ters = ters * 10 + gecici % 10;
            gecici /= 10;
        }
        return ters == sayi;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Sayı giriniz: ");
        int sayi = input.nextInt();
        System.out.println(sayi + (palindromMu(sayi) ? " palindrom sayıdır." : " palindrom sayı değildir."));
    }
}
