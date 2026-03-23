package board;

/**
 * Represents a position on the chess board.
 * Stores row and column indexes.
 */
public class Position {

    private int row;
    private int col;

    public Position(int row, int col) {

        this.row = row;
        this.col = col;

    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

}