import java.util.Scanner;

public class ArtikYil {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Yıl Giriniz: ");
        int yil = input.nextInt();
        boolean artik = (yil % 4 == 0 && yil % 100 != 0) || yil % 400 == 0;
        System.out.println(yil + (artik ? " bir artık yıldır !" : " bir artık yıl değildir !"));
    }
}
