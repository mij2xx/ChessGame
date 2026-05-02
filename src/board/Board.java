package board;

import pieces.*;

public class Board {

    private Piece[][] board;

    public Board() {
        board = new Piece[8][8];
        initializeBoard();
    }

    public Piece getPiece(int r, int c) {
        return board[r][c];
    }

    public void setPiece(int r, int c, Piece p) {
        board[r][c] = p;
    }

    public boolean movePiece(int sr, int sc, int er, int ec) {

        Piece p = board[sr][sc];

        if (p == null) return false;

        // ❌ prevent capturing your own piece
        if (board[er][ec] != null &&
            board[er][ec].getColor().equals(p.getColor())) {
            return false;
        }

        // ✅ move
        board[er][ec] = p;
        board[sr][sc] = null;

        p.setPosition(new Position(er, ec));

        return true;
    }

    private void initializeBoard() {

        // PAWNS
        for (int i = 0; i < 8; i++) {
            board[1][i] = new Pawn("black", new Position(1, i));
            board[6][i] = new Pawn("white", new Position(6, i));
        }

        // ROOKS
        board[0][0] = new Rook("black", new Position(0, 0));
        board[0][7] = new Rook("black", new Position(0, 7));
        board[7][0] = new Rook("white", new Position(7, 0));
        board[7][7] = new Rook("white", new Position(7, 7));

        // KNIGHTS
        board[0][1] = new Knight("black", new Position(0, 1));
        board[0][6] = new Knight("black", new Position(0, 6));
        board[7][1] = new Knight("white", new Position(7, 1));
        board[7][6] = new Knight("white", new Position(7, 6));

        // BISHOPS
        board[0][2] = new Bishop("black", new Position(0, 2));
        board[0][5] = new Bishop("black", new Position(0, 5));
        board[7][2] = new Bishop("white", new Position(7, 2));
        board[7][5] = new Bishop("white", new Position(7, 5));

        // QUEENS
        board[0][3] = new Queen("black", new Position(0, 3));
        board[7][3] = new Queen("white", new Position(7, 3));

        // KINGS
        board[0][4] = new King("black", new Position(0, 4));
        board[7][4] = new King("white", new Position(7, 4));
    }
}