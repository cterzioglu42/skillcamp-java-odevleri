import java.util.Scanner;

public class DortVeBesinKuvvetleri {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Sınır sayısı: ");
        int n = input.nextInt();
        for (int taban = 4; taban <= 5; taban++) {
            System.out.print(taban + "'ün kuvvetleri: ");
            for (long k = 1; k <= n; k *= taban) System.out.print(k + " ");
            System.out.println();
        }
    }
}
