import java.util.LinkedHashMap;
import java.util.Map;

public class ElemanFrekansi {
    public static void main(String[] args) {
        int[] dizi = {10, 20, 20, 10, 10, 20, 5, 20};
        Map<Integer, Integer> frekans = new LinkedHashMap<>();
        for (int n : dizi) frekans.merge(n, 1, Integer::sum);
        System.out.println("Tekrar Sayıları");
        frekans.forEach((sayi, adet) -> System.out.println(sayi + " sayısı " + adet + " kere tekrar edildi."));
    }
}
