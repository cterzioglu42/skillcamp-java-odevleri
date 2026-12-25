import java.util.Scanner;

public class SayiSiralama {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("3 sayı giriniz: ");
        int a = input.nextInt(), b = input.nextInt(), c = input.nextInt();
        int kucuk = Math.min(a, Math.min(b, c));
        int buyuk = Math.max(a, Math.max(b, c));
        int orta = a + b + c - kucuk - buyuk;
        System.out.println(kucuk + " <= " + orta + " <= " + buyuk);
    }
}
