import java.util.Scanner;

public class RecursiveUs {
    static long us(int taban, int kuvvet) {
        return kuvvet == 0 ? 1 : taban * us(taban, kuvvet - 1);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Taban değeri giriniz: ");
        int taban = input.nextInt();
        System.out.print("Üs değerini giriniz: ");
        int kuvvet = input.nextInt();
        System.out.println("Sonuç: " + us(taban, kuvvet));
    }
}
