package gui;

import javax.swing.*;
import java.awt.*;
import board.Board;
import pieces.Piece;
import pieces.King;

public class ChessGUI extends JFrame {

    private JButton[][] buttons = new JButton[8][8];
    private Board board;

    private int selectedRow = -1;
    private int selectedCol = -1;

    private boolean isWhiteTurn = true; // ✅ TURN SYSTEM

    public ChessGUI() {

        board = new Board();

        setTitle("Chess Game GUI");
        setSize(750, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(8, 8));

        buildBoard();
        updateBoard();

        setVisible(true);
    }

    private void buildBoard() {

        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {

                JButton btn = new JButton();
                btn.setFont(new Font("Segoe UI Symbol", Font.BOLD, 32));
                btn.setOpaque(true);
                btn.setContentAreaFilled(true);
                btn.setBorderPainted(false);

                int row = r;
                int col = c;

                btn.addActionListener(e -> handleClick(row, col));

                buttons[r][c] = btn;
                add(btn);
            }
        }
    }

    private void handleClick(int r, int c) {

        Piece clicked = board.getPiece(r, c);

        // STEP 1: SELECT PIECE
        if (selectedRow == -1) {

            if (clicked != null) {

                if ((isWhiteTurn && clicked.getColor().equals("white")) ||
                    (!isWhiteTurn && clicked.getColor().equals("black"))) {

                    selectedRow = r;
                    selectedCol = c;
                }
            }

            updateBoard();
            return;
        }

        // STEP 2: CANCEL SAME TILE
        if (selectedRow == r && selectedCol == c) {
            selectedRow = -1;
            selectedCol = -1;
            updateBoard();
            return;
        }

        Piece moving = board.getPiece(selectedRow, selectedCol);
        Piece target = board.getPiece(r, c);

        if (moving == null) {
            selectedRow = -1;
            selectedCol = -1;
            updateBoard();
            return;
        }

        // STEP 3: TRY MOVE
        boolean moved = board.movePiece(selectedRow, selectedCol, r, c);

        if (!moved) {
            selectedRow = -1;
            selectedCol = -1;
            updateBoard();
            return;
        }

        // STEP 4: CHECK WIN
        if (target instanceof King) {

            updateBoard();

            JOptionPane.showMessageDialog(this,
                    moving.getColor() + " wins! King captured.");

            System.exit(0);
        }

        // STEP 5: SWITCH TURN
        isWhiteTurn = !isWhiteTurn;

        // STEP 6: RESET
        selectedRow = -1;
        selectedCol = -1;

        updateBoard();
    }

    private void updateBoard() {

        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {

                JButton btn = buttons[r][c];
                Piece p = board.getPiece(r, c);

                if ((r + c) % 2 == 0) {
                    btn.setBackground(new Color(240, 217, 181));
                } else {
                    btn.setBackground(new Color(181, 136, 99));
                }

                if (p != null) {
                    btn.setText(p.getSymbol());
                    btn.setForeground(
                            p.getColor().equals("white")
                                    ? Color.WHITE
                                    : Color.BLACK
                    );
                } else {
                    btn.setText("");
                }

                if (r == selectedRow && c == selectedCol) {
                    btn.setBackground(Color.YELLOW);
                }
            }
        }
    }

    public static void main(String[] args) {
        new ChessGUI();
    }
}