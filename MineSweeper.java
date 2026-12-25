import java.util.Random;
import java.util.Scanner;

public class MineSweeper {
    private final Scanner input = new Scanner(System.in);
    private int rows;
    private int cols;
    private String[][] mines;
    private String[][] board;

    private void setup() {
        while (true) {
            rows = readInt("Satır sayısı: ");
            cols = readInt("Sütun sayısı: ");
            if (rows >= 2 && cols >= 2) break;
            System.out.println("Matris en az 2x2 boyutunda olmalıdır.");
        }
        mines = createMatrix();
        board = createMatrix();
        placeMines();
    }

    private int readInt(String message) {
        System.out.print(message);
        while (!input.hasNextInt()) {
            input.next();
            System.out.print(message);
        }
        return input.nextInt();
    }

    private String[][] createMatrix() {
        String[][] matrix = new String[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) matrix[r][c] = "-";
        }
        return matrix;
    }

    private void placeMines() {
        Random random = new Random();
        int remaining = rows * cols / 4;
        while (remaining > 0) {
            int r = random.nextInt(rows);
            int c = random.nextInt(cols);
            if (!mines[r][c].equals("*")) {
                mines[r][c] = "*";
                remaining--;
            }
        }
    }

    private void print(String[][] matrix) {
        for (String[] row : matrix) System.out.println(String.join(" ", row));
    }

    private boolean inside(int r, int c) {
        return r >= 0 && r < rows && c >= 0 && c < cols;
    }

    private int countNeighbours(int row, int col) {
        int count = 0;
        for (int r = row - 1; r <= row + 1; r++) {
            for (int c = col - 1; c <= col + 1; c++) {
                if (inside(r, c) && mines[r][c].equals("*")) count++;
            }
        }
        return count;
    }

    public void run() {
        setup();
        System.out.println("Mayınların Konumu");
        print(mines);
        System.out.println("===========================");
        System.out.println("Mayın Tarlası Oyununa Hoşgeldiniz!");
        int closed = rows * cols - rows * cols / 4;
        print(board);
        while (closed > 0) {
            int row = readInt("Satır Giriniz: ");
            int col = readInt("Sütun Giriniz: ");
            if (!inside(row, col)) {
                System.out.println("Koordinat sınırların dışında, tekrar giriniz.");
                continue;
            }
            if (!board[row][col].equals("-")) {
                System.out.println("Bu koordinat daha önce seçildi, başka bir koordinat girin.");
                continue;
            }
            if (mines[row][col].equals("*")) {
                System.out.println("Game Over!!");
                print(mines);
                return;
            }
            board[row][col] = String.valueOf(countNeighbours(row, col));
            closed--;
            System.out.println("===========================");
            print(board);
        }
        System.out.println("Oyunu Kazandınız!");
    }

    public static void main(String[] args) {
        new MineSweeper().run();
    }
}
