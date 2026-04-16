package pieces;

import board.Position;

public class Queen extends Piece {

    public Queen(String color, Position position) {
        super(color, position);
    }

    public String getSymbol() {
        return color.equals("white") ? "♕" : "♛";
    }
}