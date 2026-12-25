import java.util.Scanner;

public class CinZodyagi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] burclar = {"Maymun", "Horoz", "Köpek", "Domuz", "Fare", "Öküz", "Kaplan", "Tavşan", "Ejderha", "Yılan", "At", "Koyun"};
        System.out.print("Doğum Yılınızı Giriniz: ");
        int yil = input.nextInt();
        System.out.println("Çin Zodyağı Burcunuz: " + burclar[Math.floorMod(yil, 12)]);
    }
}
