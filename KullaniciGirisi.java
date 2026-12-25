import java.util.Scanner;

public class KullaniciGirisi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String kullanici = "patika";
        String sifre = "java123";
        System.out.print("Kullanıcı adı: ");
        String ad = input.nextLine();
        System.out.print("Şifre: ");
        String girilen = input.nextLine();
        if (!ad.equals(kullanici)) {
            System.out.println("Kullanıcı adı hatalı.");
        } else if (girilen.equals(sifre)) {
            System.out.println("Giriş yaptınız.");
        } else {
            System.out.print("Şifre yanlış. Sıfırlamak ister misiniz? (e/h): ");
            if (input.nextLine().equalsIgnoreCase("e")) {
                System.out.print("Yeni şifre: ");
                String yeni = input.nextLine();
                if (yeni.equals(sifre) || yeni.equals(girilen)) {
                    System.out.println("Şifre oluşturulamadı, lütfen başka şifre giriniz.");
                } else {
                    System.out.println("Şifre oluşturuldu");
                }
            }
        }
    }
}
