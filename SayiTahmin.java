import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class SayiTahmin {
    public static void main(String[] args) {
        int number = new Random().nextInt(100);
        Scanner input = new Scanner(System.in);
        List<Integer> wrong = new ArrayList<>();
        boolean uyarildi = false;
        int right = 0;
        while (right < 5) {
            System.out.print("Lütfen tahmininizi giriniz: ");
            int selected = input.nextInt();
            if (selected < 0 || selected > 99) {
                System.out.println("Lütfen 0-99 arasında bir değer giriniz.");
                if (uyarildi) right++;
                uyarildi = true;
                continue;
            }
            if (selected == number) {
                System.out.println("Tebrikler, doğru tahmin! Sayı: " + number);
                return;
            }
            wrong.add(selected);
            right++;
            System.out.println("Sayı, " + selected + " değerinden " + (number > selected ? "büyük." : "küçük."));
            System.out.println("Kalan hak: " + (5 - right));
        }
        System.out.println("Kaybettiniz. Sayı: " + number + ", tahminleriniz: " + wrong);
    }
}
