import javax.sound.midi.SysexMessage;

class Tile {
    private Board board;
    private boolean isBomb;
    private boolean isFlagged;
    private boolean isRevealed;
    private Position position;
    private final Tile[] neighbours;
    private int neighbourCount = 0;
    private int neighbouringMines;

    Tile(Board board, Position position, boolean isBomb) {
        this.board = board;
        this.isBomb = isBomb;
        this.isFlagged = false;
        this.isRevealed = false;
        this.position = position;
        this.neighbours = new Tile[8];
        this.neighbourCount = 0;
        this.neighbouringMines = 0;
    }

    void addNeighbour(Tile t) {
        neighbours[neighbourCount] = t;
        if (t.isBomb) {
            neighbouringMines += 1;
        }
        neighbourCount += 1;
    }

    boolean click() {
        // returns isBomb
        if (isRevealed || isFlagged) {
            return false;
        }

        isRevealed = true;
        if (!isBomb && neighbouringMines == 0) {
            for (int i = 0; i < neighbourCount; i++) {
                neighbours[i].click();
            }
        }
        return isBomb;
    }

    void flag() {
        if (isRevealed) {
            return;
        }
        isFlagged = !isFlagged;
    }

    void draw() {
        // TODO
        if (isFlagged) {
            System.out.print("F");
        } else if (isRevealed) {
            if (isBomb) {
                System.out.print("B");
            } else {
                System.out.print(neighbouringMines);
            }
        } else {
            System.out.print("X");
        }
    }
}