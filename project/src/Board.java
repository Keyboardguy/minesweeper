import java.util.Arrays;

class Board {
    private int width;
    private int height;
    private Tile[][] tiles;
    private int remainingFlags;
    private int mineCount;
    private boolean alive = false;

    Board(int w, int h, int mineCount) {
        width = w;
        height = h;
        tiles = new Tile[h][w];
        alive = true;

        Boolean[] minePlacement = new Boolean[width*height];
        Arrays.fill(minePlacement,false);
        Arrays.fill(minePlacement, 0, mineCount, true);
        shuffleArray(minePlacement);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                boolean isMine = minePlacement[height*y+x];
                Position minePos = new Position(x, y);
                addTile(minePos, isMine);
            }
        }

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                addTileToNeighbours(new Position(x, y));
            }
        }
    }

    private void addTileToNeighbours(Position p) {
        Tile t = getTile(p);
        for (int x = -1; x <= 1; x++) {
            for (int y = -1; y <= 1; y++) {
                Position neighbourPos = new Position(p.getX() + x, p.getY() + y);
                if (outOfBounds(neighbourPos) || (x == 0 && y == 0)) {
                    // same tile or not on board
                    continue;
                }
                getTile(neighbourPos).addNeighbour(t);
            }
        }
    }

    boolean outOfBounds(Position p) {
        return p.getX() < 0 || p.getX() >= width || p.getY() < 0 || p.getY() >= height;
    }

    Tile getTile(Position p) {
        return tiles[p.getY()][p.getX()];
    }
    static <T> void shuffleArray(T[] arr) {
        for (int i = arr.length-1; i >= 0; i--) {
            int chosen = (int) (Math.random() * (i+1));
            T temp = arr[i];
            arr[i] = arr[chosen];
            arr[chosen] = temp;
        }
    }

    void addTile(Position p, boolean isBomb) {
        if (p.getX() >= width || p.getY() >= height) {
            // since indexed the positions are indexed at 0,0 - its >=
            throw new IndexOutOfBoundsException(
                    "Position " + p.getX() + "," + p.getY() + " is off board."
            );
        }
        tiles[p.getY()][p.getX()] = new Tile(this, p, isBomb);
    }

    void clickTile(Position p) {
        boolean lost = getTile(p).click();

        if (lost) {
            lose();
        }
    }

    void flagTile(Position p) {
        getTile(p).flag();
    }

    private void lose() {
        // TODO
        System.out.println("lost");
        alive = false;
    }

    boolean isAlive() {
        return alive;
    }

    void drawBoard() {
        // todo
        for (int y = height-1; y >= 0; y--) {
            for (int x = 0; x < width; x++) {
                tiles[y][x].draw();
                System.out.print(" ");
            }
            System.out.println();
        }
    }

}