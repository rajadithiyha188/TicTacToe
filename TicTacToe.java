public static void main(String[] args) {

    char[][] board = createBoard();
    displayBoard(board);

    char currentSymbol = 'X'; // start with X
    boolean gameOver = false;

    Scanner sc = new Scanner(System.in);

    while (!gameOver) {

        System.out.println("\nCurrent Player: " + currentSymbol);

        // User input
        System.out.print("Enter slot (1-9): ");
        int slot = sc.nextInt();

        int[] pos = convertSlotToPosition(slot);
        int row = pos[0];
        int col = pos[1];

        if (isValidMove(board, row, col)) {

            placeMove(board, row, col, currentSymbol);
            displayBoard(board);

            // Check win
            if (checkWin(board, currentSymbol)) {
                System.out.println("Player " + currentSymbol + " Wins! 🎉");
                gameOver = true;
            }

            // Check draw
            else if (isDraw(board)) {
                System.out.println("Game is Draw!");
                gameOver = true;
            }

            else {
                currentSymbol = switchPlayer(currentSymbol);
            }

        } else {
            System.out.println("Invalid Move ❌ Try again");
        }
    }
}