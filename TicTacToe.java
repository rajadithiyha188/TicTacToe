// UC7: Computer move
public static void computerMove(char[][] board) {

    Random random = new Random();
    int row, col;

    while (true) {

        int slot = random.nextInt(9) + 1;

        int[] pos = convertSlotToPosition(slot);
        row = pos[0];
        col = pos[1];

        if (isValidMove(board, row, col)) {
            placeMove(board, row, col, 'O'); // Computer = O
            System.out.println("\nComputer chose slot: " + slot);
            break;
        }
    }
}