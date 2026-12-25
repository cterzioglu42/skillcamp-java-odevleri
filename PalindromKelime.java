import java.util.Scanner;

public class PalindromKelime {
    static boolean isPalindrome(String str) {
        String ters = new StringBuilder(str).reverse().toString();
        return str.equalsIgnoreCase(ters);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Kelime giriniz: ");
        String kelime = input.nextLine().trim();
        System.out.println(kelime + (isPalindrome(kelime) ? " palindromik bir kelimedir." : " palindromik değildir."));
    }
}
