/**
 * TicTacToe
 * UC8 conrol the continous game loop and alternates
 * turns until the game ends.
 * @author Developer
 * @version 8.0
 */

public class TicTacToe {

    static boolean isHumanTurn = true;
    static boolean gameOver = false;

    public static void main(String[] args) {

        while (!gameOver) {

            if (isHumanTurn) {
                System.out.println("Human's turn");
                // human move logic here
            } else {
                System.out.println("Computer's turn");
                // computer move logic here
            }

            // Placeholder for win/draw check
            gameOver = true;   // is only there so the sample doesn’t run forever
							   // later that line can be replaced by real checks like: win detected, draw detected

            // Switch turn
            isHumanTurn = !isHumanTurn;
        }
    }
}



