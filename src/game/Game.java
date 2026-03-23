package game;

import board.Board;
import utils.MoveParser;
import board.Position;

import java.util.Scanner;

/**
 * Main game controller class.
 */
public class Game {

    private Board board;
    private String currentTurn;

    public Game() {

        board = new Board();
        currentTurn = "white";

    }

    /**
     * Starts the chess game loop.
     */
    public void start() {

        board.initialize();

        Scanner scanner = new Scanner(System.in);

        while (true) {

            board.display();

            System.out.println(currentTurn + " move:");
            System.out.print("Enter move (ex: E2 E4): ");

            String input = scanner.nextLine();

            // Validate simple move format
            if (!input.matches("[A-H][1-8] [A-H][1-8]")) {

                System.out.println("Invalid move format.");
                continue;

            }

            String[] parts = input.split(" ");

            Position from = MoveParser.parsePosition(parts[0]);
            Position to = MoveParser.parsePosition(parts[1]);

            // Phase 1 does not implement full movement logic yet
            System.out.println("Move from " + parts[0] + " to " + parts[1] + " accepted.");

            // Switch player turn
            if (currentTurn.equals("white"))
                currentTurn = "black";
            else
                currentTurn = "white";

        }
    }
}