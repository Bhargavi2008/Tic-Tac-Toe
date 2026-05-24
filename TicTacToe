class TicTacToe {

    // Create 3x3 board
    static char[][] board = new char[3][3];

    // Main method
    public static void main(String[] args) {

        // Initialize board
        initializeBoard();

        // Print board
        printBoard();
    }

    // Method to initialize board with '-'
    static void initializeBoard() {

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col] = '-';
            }
        }
    }

    // Method to print board
    static void printBoard() {

        System.out.println("Empty Tic-Tac-Toe Board:");

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                System.out.print(board[row][col] + " ");
            }
            System.out.println();
        }
    }
}