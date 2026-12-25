import java.util.Scanner;

public class UcgenAlani {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("a kenarı: ");
        double a = input.nextDouble();
        System.out.print("b kenarı: ");
        double b = input.nextDouble();
        System.out.print("c kenarı: ");
        double c = input.nextDouble();
        if (a + b <= c || a + c <= b || b + c <= a) {
            System.out.println("Bu kenarlarla üçgen oluşturulamaz.");
            return;
        }
        double u = (a + b + c) / 2;
        double alan = Math.sqrt(u * (u - a) * (u - b) * (u - c));
        System.out.println("Üçgenin çevresi: " + 2 * u);
        System.out.println("Üçgenin alanı: " + alan);
    }
}
