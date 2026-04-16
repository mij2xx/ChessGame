package pieces;

import board.Position;

public class Knight extends Piece {

    public Knight(String color, Position position) {
        super(color, position);
    }

    public String getSymbol() {
        return color.equals("white") ? "♘" : "♞";
    }
}