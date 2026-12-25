import java.util.Scanner;

public class AtmSwitch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int hak = 3;
        int bakiye = 1500;
        while (hak > 0) {
            System.out.print("Kullanıcı Adınız: ");
            String ad = input.next();
            System.out.print("Parolanız: ");
            String parola = input.next();
            if (ad.equals("patika") && parola.equals("dev123")) {
                System.out.println("Merhaba, Kodluyoruz Bankasına Hoşgeldiniz!");
                int secim;
                do {
                    System.out.println("1-Para yatırma\n2-Para Çekme\n3-Bakiye Sorgula\n4-Çıkış Yap");
                    System.out.print("İşlem seçiniz: ");
                    secim = input.nextInt();
                    switch (secim) {
                        case 1:
                            System.out.print("Para miktarı: ");
                            bakiye += input.nextInt();
                            break;
                        case 2:
                            System.out.print("Para miktarı: ");
                            int miktar = input.nextInt();
                            if (miktar > bakiye) System.out.println("Bakiye yetersiz.");
                            else bakiye -= miktar;
                            break;
                        case 3:
                            System.out.println("Bakiyeniz: " + bakiye);
                            break;
                        case 4:
                            System.out.println("Tekrar görüşmek üzere.");
                            break;
                        default:
                            System.out.println("Geçersiz seçim.");
                    }
                } while (secim != 4);
                return;
            }
            hak--;
            System.out.println("Hatalı giriş. Kalan hakkınız: " + hak);
        }
        System.out.println("Hesabınız bloke olmuştur.");
    }
}
