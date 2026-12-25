public class BHarfi {
    public static void main(String[] args) {
        String[][] letter = new String[7][4];
        for (int i = 0; i < letter.length; i++) {
            for (int j = 0; j < letter[i].length; j++) {
                boolean yatay = i % 3 == 0;
                boolean dikey = j == 0 || j == letter[i].length - 1;
                letter[i][j] = yatay || dikey ? " *" : "  ";
            }
        }
        for (String[] row : letter) {
            System.out.println(String.join("", row));
        }
    }
}
