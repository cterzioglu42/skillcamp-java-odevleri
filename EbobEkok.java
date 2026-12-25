import java.util.Scanner;

public class EbobEkok {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("n1: ");
        int n1 = input.nextInt();
        System.out.print("n2: ");
        int n2 = input.nextInt();
        int ebob = Math.min(n1, n2);
        while (n1 % ebob != 0 || n2 % ebob != 0) ebob--;
        System.out.println("EBOB: " + ebob);
        System.out.println("EKOK: " + (long) n1 * n2 / ebob);
    }
}
