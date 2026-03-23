package pieces;

import board.Position;
import java.util.ArrayList;
import java.util.List;

/**
 * King chess piece.
 */
public class King extends Piece {

    public King(String color, Position position) {

        super(color, position);

    }

    @Override
    public List<Position> possibleMoves() {

        return new ArrayList<>();

    }

    @Override
    public String getSymbol() {

        return color.equals("white") ? "wK" : "bK";

    }
}