package pieces;

import board.Position;
import java.util.List;

/**
 * Abstract class representing a chess piece.
 * All specific pieces inherit from this class.
 */
public abstract class Piece {

    protected String color;
    protected Position position;

    public Piece(String color, Position position) {

        this.color = color;
        this.position = position;

    }

    public String getColor() {
        return color;
    }

    public Position getPosition() {
        return position;
    }

    /**
     * Updates the piece position after a move.
     */
    public void move(Position newPosition) {

        position = newPosition;

    }

    /**
     * Each piece must define how it moves.
     * Movement logic will be added later phases.
     */
    public abstract List<Position> possibleMoves();

    /**
     * Returns a short text symbol used for board display.
     */
    public abstract String getSymbol();

}