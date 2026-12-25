import java.util.Scanner;

public class KdvHesaplama {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Tutarı giriniz: ");
        double tutar = input.nextDouble();
        double oran = (tutar >= 0 && tutar <= 1000) ? 0.18 : 0.08;
        double kdv = tutar * oran;
        System.out.println("KDV'siz Fiyat: " + tutar);
        System.out.println("KDV'li Fiyat: " + (tutar + kdv));
        System.out.println("KDV Tutarı: " + kdv);
    }
}
