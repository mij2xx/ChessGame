package pieces;

import board.Position;

public class Bishop extends Piece {

    public Bishop(String color, Position position) {
        super(color, position);
    }

    public String getSymbol() {
        return color.equals("white") ? "♗" : "♝";
    }
}