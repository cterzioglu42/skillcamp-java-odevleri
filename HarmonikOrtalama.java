public class HarmonikOrtalama {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};
        double seri = 0;
        for (int n : numbers) seri += 1.0 / n;
        System.out.println("Harmonik ortalama: " + numbers.length / seri);
    }
}
