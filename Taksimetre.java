import java.util.Scanner;

public class Taksimetre {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Gidilen mesafe (KM): ");
        double km = input.nextDouble();
        double tutar = Math.max(20, 10 + km * 2.20);
        System.out.println("Taksimetre tutarı: " + tutar + " TL");
    }
}
