import java.util.Scanner;

class Game {
    private static Board board;

    public static void newGame(int width, int height, int mines) {
        board = new Board(width, height, mines);
        gameLoop();
    }

    private static void gameLoop() {
        while (board.isAlive()) {
            board.drawBoard();
            Scanner user = new Scanner(System.in);
            System.out.print("Enter X: ");
            int nextX = user.nextInt();

            System.out.print("Enter Y: ");
            int nextY = user.nextInt();

            System.out.print("Flag? (1 or 0): ");
            int flag = user.nextInt();

            Position tileToClick = new Position(nextX, nextY);
            if (board.outOfBounds(tileToClick)) {
                continue;
            }

            if (flag == 1) {
                board.flagTile(tileToClick);
            } else {
                board.clickTile(tileToClick);
            }
        }
        board.drawBoard();
    }

}

public class Main {
    public static void main() {
        Game.newGame(5,5,3);
    }
}