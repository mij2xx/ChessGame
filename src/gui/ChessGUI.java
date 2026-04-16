package gui;

import javax.swing.*;
import java.awt.*;
import board.Board;
import pieces.Piece;

public class ChessGUI extends JFrame {

    private JButton[][] buttons = new JButton[8][8];
    private Board board;

    private int selectedRow = -1;
    private int selectedCol = -1;

    public ChessGUI() {

        board = new Board();

        setTitle("Chess Game");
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

        Piece p = board.getPiece(r, c);

        if (selectedRow == -1) {
            if (p != null) {
                selectedRow = r;
                selectedCol = c;
            }
        } else {

            Piece target = board.getPiece(r, c);

            // KING CAPTURE WIN
            if (target != null &&
                    (target.getSymbol().equals("♔") || target.getSymbol().equals("♚"))) {

                JOptionPane.showMessageDialog(this,
                        board.getPiece(selectedRow, selectedCol).getColor() + " wins!");
                System.exit(0);
            }

            board.movePiece(selectedRow, selectedCol, r, c);

            selectedRow = -1;
            selectedCol = -1;

            updateBoard();
        }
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
                    btn.setForeground(p.getColor().equals("white")
                            ? Color.WHITE
                            : Color.BLACK);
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