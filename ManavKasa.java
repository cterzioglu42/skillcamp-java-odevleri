import java.util.Scanner;

public class ManavKasa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] urunler = {"Armut", "Elma", "Domates", "Muz", "Patlıcan"};
        double[] fiyatlar = {2.14, 3.67, 1.11, 0.95, 5.00};
        double toplam = 0;
        for (int i = 0; i < urunler.length; i++) {
            System.out.print(urunler[i] + " Kaç Kilo ? : ");
            toplam += input.nextDouble() * fiyatlar[i];
        }
        System.out.printf("Toplam Tutar : %.2f TL%n", toplam);
    }
}
