import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    // UC1
    public static char[][] createBoard() {
        char[][] board = new char[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
        return board;
    }

    public static void displayBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // UC2
    public static void tossAndAssign() {
        Random random = new Random();
        int toss = random.nextInt(2);

        if (toss == 0)
            System.out.println("\nPlayer 1 starts (X)");
        else
            System.out.println("\nPlayer 2 starts (X)");
    }

    // UC3
    public static int getUserInput() {
        Scanner sc = new Scanner(System.in);

        System.out.print("\nEnter slot (1-9): ");
        return sc.nextInt();
    }

    // UC4
    public static int[] convertSlotToPosition(int slot) {
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;
        return new int[]{row, col};
    }

    // ✅ UC5: Validate move
    public static boolean isValidMove(char[][] board, int row, int col) {

        // Check bounds
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        // Check if cell is empty
        if (board[row][col] != '-') {
            return false;
        }

        return true;
    }

    public static void main(String[] args) {

        char[][] board = createBoard();
        displayBoard(board);

        tossAndAssign();

        int slot = getUserInput();

        int[] pos = convertSlotToPosition(slot);

        int row = pos[0];
        int col = pos[1];

        // Validate move
        if (isValidMove(board, row, col)) {
            System.out.println("Valid Move ✅");
        } else {
            System.out.println("Invalid Move ❌");
        }
    }
}