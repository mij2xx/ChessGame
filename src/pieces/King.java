package pieces;

import board.Position;

public class King extends Piece {

    public King(String color, Position position) {
        super(color, position);
    }

    public String getSymbol() {
        return color.equals("white") ? "♔" : "♚";
    }
}