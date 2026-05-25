import java.util.Scanner;

class TicTacToe {

    Scanner scanner = new Scanner(System.in);

    public int getPlayerSlot() {
        System.out.println("Enter slot number (1-9): ");
        int slot = scanner.nextInt();
        return slot;
    }

    public static void main(String[] args) {

        TicTacToe game = new TicTacToe();

        int playerSlot = game.getPlayerSlot();

        System.out.println("Player selected slot: " + playerSlot);
    }
}