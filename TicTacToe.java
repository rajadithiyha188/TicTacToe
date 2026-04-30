import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    // UC1: Create board
    public static char[][] createBoard() {
        char[][] board = new char[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
        return board;
    }

    // UC1: Display board
    public static void displayBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // UC2: Toss
    public static void tossAndAssign() {
        Random random = new Random();
        int toss = random.nextInt(2);

        if (toss == 0) {
            System.out.println("\nPlayer 1 starts (X)");
        } else {
            System.out.println("\nPlayer 2 starts (X)");
        }
    }

    // ✅ UC3: Get user input
    public static int getUserInput() {

        Scanner sc = new Scanner(System.in);

        System.out.print("\nEnter slot (1-9): ");
        int slot = sc.nextInt();

        return slot;
    }

    public static void main(String[] args) {

        // UC1
        char[][] board = createBoard();
        displayBoard(board);

        // UC2
        tossAndAssign();

        // UC3
        int slot = getUserInput();
        System.out.println("You selected slot: " + slot);
    }
}