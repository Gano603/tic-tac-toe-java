import java.util.Random;

public class Board implements BoardInterface{

    final char user = 'X';
    final char opponent = 'O';
    private char turn;

    private final char[][] board = {
            {'_', '_', '_'},
            {'_', '_', '_'},
            {'_', '_', '_'}};

    Board() {
        Random rand = new Random();
        this.turn = rand.nextInt(0, 2) == 1 ? user : opponent;
    }

    @Override
    public char getTurn() {
        return turn;
    }

    @Override
    public void print() {
        for (char[] row : board) {
            for (int i = 0; i < row.length; i++) {
                System.out.print(row[i]);
                if (!(i == (row.length - 1))) {
                    System.out.print(" | ");
                }
            }
            System.out.println();
        }
    }

    @Override
    public void entry(int row, int col) {
        try {
            if (board[row][col] == '_') {
                board[row][col] = turn;
                turn = turn == user ? opponent : user;
            } else {
                System.out.println("\nInvalid Entry. Enter again.");
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("\nEntry is out of bounds.");
            System.out.println("Enter a valid entry.\n");
        }
    }

    @Override
    public boolean isBoardFull() {
        for (char[] row : board) {
            for (char c : row) {
                if (c == '_') {
                    return false;
                }
            }
        }

        return true;
    }

    @Override
    public boolean hasWinner() {
        // Row Check
        for (char[] row : board) {
            if ((row[0] == row[1] && row[1] == row[2]) && row[0] != '_') {
                return true;
            }
        }

        // Column Check
        for (int i = 0; i < board[0].length; i++) {
            if ((board[i][0] == board[i][1] && board[i][1] == board[i][2]) && board[i][0] != '_') {
                return true;
            }
        }

        return (((board[0][0] == board[1][1] && board[1][1] == board[2][2]) && board[1][1] != '_') || (board[0][2] == board[1][1] && board[1][1] == board[2][0]) && board[1][1] != '_');
    }

    @Override
    public char getWinner() {
        return turn == user ? opponent : user;
    }
}
