import java.util.Scanner;

public class DaireDilimi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final double PI = 3.14;
        System.out.print("Yarıçap: ");
        double r = input.nextDouble();
        System.out.print("Merkez açısı: ");
        double aci = input.nextDouble();
        System.out.println("Daire diliminin alanı: " + (PI * r * r * aci) / 360);
    }
}
