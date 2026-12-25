import java.util.Scanner;

public class UsluSayi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Taban: ");
        int taban = input.nextInt();
        System.out.print("Üs: ");
        int us = input.nextInt();
        long sonuc = 1;
        for (int i = 0; i < us; i++) sonuc *= taban;
        System.out.println("Sonuç: " + sonuc);
    }
}
