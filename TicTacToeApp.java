/**
 * TicTacToe
 * UC6 places a player's symbol on the board at the given position.
 * This use case focuses on updating game state.
 * @author Developer
 * @version 6.0
 */
 
public class TicTacToe {

    static char[][] board = new char[3][3];

    public static void main(String[] args) {
        placeMove(0, 0, 'X');
        System.out.println(board[0][0]);
    }

    // Placing symbol on board
    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }
}

