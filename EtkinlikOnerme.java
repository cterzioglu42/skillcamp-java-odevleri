import java.util.Scanner;

public class EtkinlikOnerme {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Sıcaklık: ");
        int sicaklik = input.nextInt();
        String oneri = sicaklik < 5 ? "Kayak"
                : sicaklik < 15 ? "Sinema"
                : sicaklik <= 25 ? "Piknik"
                : "Yüzme";
        System.out.println("Önerilen etkinlik: " + oneri);
    }
}
