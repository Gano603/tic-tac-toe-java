import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Board board = new Board();

        int row, column;
        board.print();

        while (!board.isBoardFull() && !board.hasWinner()) {
            System.out.println("It's " + board.getTurn() + "'s turn\n");
            System.out.print("Enter row for your entry (1-3):");
            row = scanner.nextInt() - 1;
            System.out.print("Enter column for your entry (1-3):");
            column = scanner.nextInt() - 1;

            board.entry(row, column);

            board.print();
        }

        if (board.isBoardFull()) System.out.println("The game is Draw. Try Again!!!");
        else if (board.hasWinner()) System.out.println("The Winner is " + board.getWinner() + ". Congrats!!!");

        scanner.close();
    }
}