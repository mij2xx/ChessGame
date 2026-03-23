package utils;

import board.Position;

/**
 * Helper class to convert chess notation into board coordinates.
 */
public class MoveParser {

    /**
     * Converts positions like "E2" into array indexes.
     */
    public static Position parsePosition(String input) {

        char column = input.charAt(0);
        char row = input.charAt(1);

        int col = column - 'A';
        int r = 8 - Character.getNumericValue(row);

        return new Position(r, col);

    }
}