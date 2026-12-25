import java.util.Scanner;

public class YildizElmas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Bir sayı giriniz: ");
        int n = input.nextInt();
        for (int i = -(n - 1); i < n; i++) {
            int satir = n - 1 - Math.abs(i);
            System.out.println(" ".repeat(n - 1 - satir) + "*".repeat(2 * satir + 1));
        }
    }
}
