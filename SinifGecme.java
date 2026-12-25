import java.util.Scanner;

public class SinifGecme {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] dersler = {"Matematik", "Fizik", "Türkçe", "Kimya", "Müzik"};
        int toplam = 0, adet = 0;
        for (String ders : dersler) {
            System.out.print(ders + " notunuz: ");
            int not = input.nextInt();
            if (not >= 0 && not <= 100) {
                toplam += not;
                adet++;
            }
        }
        if (adet == 0) {
            System.out.println("Geçerli not girilmedi.");
            return;
        }
        double ortalama = (double) toplam / adet;
        System.out.println("Ortalama: " + ortalama);
        System.out.println(ortalama >= 55 ? "Sınıfı geçtiniz." : "Sınıfta kaldınız.");
    }
}
