package pieces;

import board.Position;

public class Pawn extends Piece {

    public Pawn(String color, Position position) {
        super(color, position);
    }

    public String getSymbol() {
        return color.equals("white") ? "♙" : "♟";
    }
}