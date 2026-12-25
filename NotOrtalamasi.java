import java.util.Scanner;

public class NotOrtalamasi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] dersler = {"Matematik", "Fizik", "Kimya", "Türkçe", "Tarih", "Müzik"};
        double toplam = 0;
        for (String ders : dersler) {
            System.out.print(ders + " notunuz: ");
            toplam += input.nextDouble();
        }
        double ortalama = toplam / dersler.length;
        System.out.println("Ortalamanız: " + ortalama);
        System.out.println(ortalama > 60 ? "Sınıfı Geçti" : "Sınıfta Kaldı");
    }
}
