
import java.util.Scanner;

public class TicTacToe {

    static char[][] board = {
        {'1', '2', '3'},
        {'4', '5', '6'},
        {'7', '8', '9'}
    };

    static void displayBoard() {
        System.out.println("\n-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println("\n-------------");
        }
    }

    static boolean checkWinner(char player) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player &&
                board[i][1] == player &&
                board[i][2] == player)
                return true;

            if (board[0][i] == player &&
                board[1][i] == player &&
                board[2][i] == player)
                return true;
        }

        if (board[0][0] == player &&
            board[1][1] == player &&
            board[2][2] == player)
            return true;

        if (board[0][2] == player &&
            board[1][1] == player &&
            board[2][0] == player)
            return true;

        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char currentPlayer = 'X';
        int moves = 0;

        System.out.println("===== TIC TAC TOE GAME =====");

        while (moves < 9) {

            displayBoard();

            System.out.print("Player " + currentPlayer +
                             ", enter position (1-9): ");

            int position = sc.nextInt();

            if (position < 1 || position > 9) {
                System.out.println("Invalid position! Try again.");
                continue;
            }

            int row = (position - 1) / 3;
            int col = (position - 1) % 3;

            if (board[row][col] == 'X' ||
                board[row][col] == 'O') {
                System.out.println("Position already occupied!");
                continue;
            }

            board[row][col] = currentPlayer;
            moves++;

            if (checkWinner(currentPlayer)) {
                displayBoard();
                System.out.println("Player " + currentPlayer +
                                   " wins!");
                sc.close();
                return;
            }

            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        displayBoard();
        System.out.println("Game Draw!");

        sc.close();
    }
}

