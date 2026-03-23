package pieces;

import board.Position;
import java.util.ArrayList;
import java.util.List;

/**
 * Knight chess piece.
 */
public class Knight extends Piece {

    public Knight(String color, Position position) {

        super(color, position);

    }

    @Override
    public List<Position> possibleMoves() {

        return new ArrayList<>();

    }

    @Override
    public String getSymbol() {

        return color.equals("white") ? "wN" : "bN";

    }
}