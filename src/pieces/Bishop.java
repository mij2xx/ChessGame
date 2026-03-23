package pieces;

import board.Position;
import java.util.ArrayList;
import java.util.List;

/**
 * Bishop chess piece.
 */
public class Bishop extends Piece {

    public Bishop(String color, Position position) {

        super(color, position);

    }

    @Override
    public List<Position> possibleMoves() {

        return new ArrayList<>();

    }

    @Override
    public String getSymbol() {

        return color.equals("white") ? "wB" : "bB";

    }
}