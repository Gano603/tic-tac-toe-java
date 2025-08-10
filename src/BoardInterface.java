public interface BoardInterface {
    void print();
    void entry(int row, int col);
    boolean isBoardFull();
    boolean hasWinner();
    char getWinner();
    char getTurn();
}