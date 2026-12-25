import java.util.LinkedHashSet;
import java.util.HashSet;
import java.util.Set;

public class TekrarEdenCiftSayilar {
    public static void main(String[] args) {
        int[] list = {3, 7, 3, 3, 2, 9, 10, 21, 1, 33, 9, 1, 2, 10, 4, 4};
        Set<Integer> gorulen = new HashSet<>();
        Set<Integer> tekrar = new LinkedHashSet<>();
        for (int n : list) {
            if (!gorulen.add(n) && n % 2 == 0) tekrar.add(n);
        }
        System.out.println("Tekrar eden çift sayılar: " + tekrar);
    }
}
