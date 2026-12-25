import java.util.Scanner;

public class UcakBileti {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Mesafeyi km türünden giriniz: ");
        int km = input.nextInt();
        System.out.print("Yaşınızı giriniz: ");
        int yas = input.nextInt();
        System.out.print("Yolculuk tipini giriniz (1 => Tek Yön, 2 => Gidiş Dönüş): ");
        int tip = input.nextInt();
        if (km <= 0 || yas <= 0 || (tip != 1 && tip != 2)) {
            System.out.println("Hatalı Veri Girdiniz !");
            return;
        }
        double tutar = km * 0.10;
        if (yas < 12) tutar *= 0.50;
        else if (yas <= 24) tutar *= 0.90;
        else if (yas > 65) tutar *= 0.70;
        if (tip == 2) tutar = tutar * 0.80 * 2;
        System.out.println("Toplam Tutar = " + tutar + " TL");
    }
}
