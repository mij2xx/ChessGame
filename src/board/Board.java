package board;

import pieces.*;

/**
 * Represents the chess board using an 8x8 matrix.
 */
public class Board {

    private Piece[][] board;

    public Board() {

        board = new Piece[8][8];

    }

    /**
     * Places pieces in their starting positions.
     */
    public void initialize() {

        // Pawns
        for (int i = 0; i < 8; i++) {

            board[1][i] = new Pawn("black", new Position(1, i));
            board[6][i] = new Pawn("white", new Position(6, i));

        }

        // Rooks
        board[0][0] = new Rook("black", new Position(0,0));
        board[0][7] = new Rook("black", new Position(0,7));

        board[7][0] = new Rook("white", new Position(7,0));
        board[7][7] = new Rook("white", new Position(7,7));

        // Other pieces can be added later phases
    }

    /**
     * Displays the board in the console.
     */
    public void display() {

        System.out.println("   A  B  C  D  E  F  G  H");

        for (int r = 0; r < 8; r++) {

            System.out.print((8 - r) + " ");

            for (int c = 0; c < 8; c++) {

                if (board[r][c] == null)
                    System.out.print("## ");
                else
                    System.out.print(board[r][c].getSymbol() + " ");

            }

            System.out.println();

        }
    }
}