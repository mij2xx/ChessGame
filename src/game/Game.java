package game;

import board.Board;
import java.util.Scanner;

public class Game {
    private Board board;
    private Scanner scanner;
    private boolean isWhiteTurn;

    public Game() {
        this.board = new Board(); // already initializes board
        this.scanner = new Scanner(System.in);
        this.isWhiteTurn = true;
    }

    public void start() {

        while (true) {

            board.display();

            System.out.println((isWhiteTurn ? "White" : "Black") + " move:");
            System.out.print("Enter move (ex: E2 E4): ");

            String input = scanner.nextLine().toUpperCase().trim();

            if (input.equals("EXIT")) break;

            String[] parts = input.split(" ");

            if (parts.length == 2 && parts[0].length() == 2 && parts[1].length() == 2) {

                int startCol = parts[0].charAt(0) - 'A';
                int startRow = 8 - Character.getNumericValue(parts[0].charAt(1));

                int endCol = parts[1].charAt(0) - 'A';
                int endRow = 8 - Character.getNumericValue(parts[1].charAt(1));

                boolean moved = board.movePiece(startRow, startCol, endRow, endCol);

                if (moved) {
                    isWhiteTurn = !isWhiteTurn;
                } else {
                    System.out.println("Move failed. Try again.");
                }

            } else {
                System.out.println("Invalid format! Use E2 E4");
            }
        }

        System.out.println("Game ended.");
    }
}