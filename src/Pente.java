import java.util.Scanner;
public class Pente {
    public static void main(String[] args) {

        // make a 19 by 19 board
        char[][] board = new char[19][19];

        // fill every spot with a dot, dot means empty
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                board[row][col] = '.';
            }
        }

        Scanner scan = new Scanner(System.in);

        // moon goes first
        char current = 'M';

        // keep playing, turn after turn
        while (true) {

            // ask the player for a row
            System.out.print("Enter row: ");
            int row = scan.nextInt();

            // ask the player for a column
            System.out.print("Enter column: ");
            int col = scan.nextInt();

            // check if the row and column are on the board
            if (row < 0 || row > 18 || col < 0 || col > 18) {
                System.out.println("Out of bounds. Use 0 to 18.");
            } else if (board[row][col] == '.') {
                // if the spot is empty put the current stone there
                board[row][col] = current;

                // switch to the other player
                if (current == 'M') {
                    current = 'R';
                } else {
                    current = 'M';
                }
            } else {
                // if not empty say it is taken
                System.out.println("That spot is taken. Try again.");
            }

            // print the board
            for (int r = 0; r < board.length; r++) {
                for (int c = 0; c < board[r].length; c++) {
                    System.out.print(board[r][c] + " ");
                }
                System.out.println();
            }
        }

        // close scanner
        // scan.close();
    }
}
