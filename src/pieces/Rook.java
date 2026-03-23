package pieces;

import board.Position;
import java.util.ArrayList;
import java.util.List;

/**
 * Rook chess piece.
 */
public class Rook extends Piece {

    public Rook(String color, Position position) {

        super(color, position);

    }

    @Override
    public List<Position> possibleMoves() {

        return new ArrayList<>();

    }

    @Override
    public String getSymbol() {

        return color.equals("white") ? "wR" : "bR";

    }
}