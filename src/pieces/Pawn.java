package pieces;

import board.Position;
import java.util.ArrayList;
import java.util.List;

/**
 * Pawn chess piece.
 */
public class Pawn extends Piece {

    public Pawn(String color, Position position) {

        super(color, position);

    }

    @Override
    public List<Position> possibleMoves() {

        // Phase 1 does not require full movement rules
        return new ArrayList<>();

    }

    @Override
    public String getSymbol() {

        return color.equals("white") ? "wp" : "bp";

    }
}