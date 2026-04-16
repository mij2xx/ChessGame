package board;

import pieces.*;

public class Board {

    private Piece[][] board = new Piece[8][8];

    public Board() {
        initialize();
    }

    public Piece getPiece(int r, int c) {
        return board[r][c];
    }

    public void initialize() {

        // clear
        for (int r = 0; r < 8; r++)
            for (int c = 0; c < 8; c++)
                board[r][c] = null;

        // pawns
        for (int i = 0; i < 8; i++) {
            board[1][i] = new Pawn("black", new Position(1, i));
            board[6][i] = new Pawn("white", new Position(6, i));
        }

        // rooks
        board[0][0] = new Rook("black", new Position(0,0));
        board[0][7] = new Rook("black", new Position(0,7));
        board[7][0] = new Rook("white", new Position(7,0));
        board[7][7] = new Rook("white", new Position(7,7));

        // knights
        board[0][1] = new Knight("black", new Position(0,1));
        board[0][6] = new Knight("black", new Position(0,6));
        board[7][1] = new Knight("white", new Position(7,1));
        board[7][6] = new Knight("white", new Position(7,6));

        // bishops
        board[0][2] = new Bishop("black", new Position(0,2));
        board[0][5] = new Bishop("black", new Position(0,5));
        board[7][2] = new Bishop("white", new Position(7,2));
        board[7][5] = new Bishop("white", new Position(7,5));

        // queens
        board[0][3] = new Queen("black", new Position(0,3));
        board[7][3] = new Queen("white", new Position(7,3));

        // kings
        board[0][4] = new King("black", new Position(0,4));
        board[7][4] = new King("white", new Position(7,4));
    }

    public boolean movePiece(int sr, int sc, int er, int ec) {

        Piece p = board[sr][sc];
        if (p == null) return false;

        board[er][ec] = p;
        board[sr][sc] = null;

        return true;
    }
}