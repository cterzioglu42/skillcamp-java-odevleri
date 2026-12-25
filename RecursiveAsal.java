import java.util.Scanner;

public class RecursiveAsal {
    static boolean asalMi(int sayi, int bolen) {
        if (sayi < 2) return false;
        if ((long) bolen * bolen > sayi) return true;
        return sayi % bolen != 0 && asalMi(sayi, bolen + 1);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Sayı Giriniz: ");
        int sayi = input.nextInt();
        System.out.println(sayi + (asalMi(sayi, 2) ? " sayısı ASALDIR !" : " sayısı ASAL değildir !"));
    }
}
