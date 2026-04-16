package pieces;

import board.Position;

public class Rook extends Piece {

    public Rook(String color, Position position) {
        super(color, position);
    }

    public String getSymbol() {
        return color.equals("white") ? "♖" : "♜";
    }
}