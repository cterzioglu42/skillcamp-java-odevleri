import java.util.Scanner;

public class EnYakinSayilar {
    public static void main(String[] args) {
        int[] list = {15, 12, 788, 1, -1, -778, 2, 0};
        Scanner input = new Scanner(System.in);
        System.out.print("Girilen Sayı: ");
        int sayi = input.nextInt();
        Integer kucuk = null, buyuk = null;
        for (int i : list) {
            if (i < sayi && (kucuk == null || i > kucuk)) kucuk = i;
            if (i > sayi && (buyuk == null || i < buyuk)) buyuk = i;
        }
        System.out.println("Küçük en yakın sayı: " + (kucuk == null ? "yok" : kucuk));
        System.out.println("Büyük en yakın sayı: " + (buyuk == null ? "yok" : buyuk));
    }
}
