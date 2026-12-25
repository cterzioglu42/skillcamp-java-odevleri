public class MatrisTranspozu {
    static void yazdir(int[][] m) {
        for (int[] satir : m) {
            for (int v : satir) System.out.print(v + " ");
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] matris = {{2, 3, 4}, {5, 6, 4}};
        int[][] transpoze = new int[matris[0].length][matris.length];
        for (int i = 0; i < matris.length; i++) {
            for (int j = 0; j < matris[i].length; j++) transpoze[j][i] = matris[i][j];
        }
        System.out.println("Matris:");
        yazdir(matris);
        System.out.println("Transpoze:");
        yazdir(transpoze);
    }
}
