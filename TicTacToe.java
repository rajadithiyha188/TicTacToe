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
        int slot = sc.nextInt();

        return slot;
    }

    // ✅ UC4: Convert slot to row & column
    public static int[] convertSlotToPosition(int slot) {

        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;

        return new int[]{row, col};
    }

    public static void main(String[] args) {

        char[][] board = createBoard();
        displayBoard(board);

        tossAndAssign();

        int slot = getUserInput();

        int[] position = convertSlotToPosition(slot);

        System.out.println("Row: " + position[0]);
        System.out.println("Column: " + position[1]);
    }
}