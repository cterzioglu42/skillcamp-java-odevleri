import java.util.Scanner;

public class Kombinasyon {
    static long faktoriyel(int n) {
        long sonuc = 1;
        for (int i = 2; i <= n; i++) sonuc *= i;
        return sonuc;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("n: ");
        int n = input.nextInt();
        System.out.print("r: ");
        int r = input.nextInt();
        if (r < 0 || n < r || n > 20) {
            System.out.println("0 <= r <= n <= 20 olmalıdır.");
            return;
        }
        System.out.println("C(" + n + "," + r + ") = " + faktoriyel(n) / (faktoriyel(r) * faktoriyel(n - r)));
    }
}
