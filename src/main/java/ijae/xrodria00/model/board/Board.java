package ijae.xrodria00.model.board;

/**
 * Board containing tiles and bounds checking.
 */
public final class Board {

    private final int rows;
    private final int cols;
    private final Tile[][] grid;

    public Board(int rows, int cols) {
        if (rows <= 0 || cols <= 0) throw new IllegalArgumentException("Invalid board size.");
        this.rows = rows;
        this.cols = cols;
        this.grid = new Tile[rows][cols];
    }

    public int rows() { return rows; }
    public int cols() { return cols; }

    public boolean inBounds(Position p) {
        return p.row() >= 0 && p.row() < rows && p.col() >= 0 && p.col() < cols;
    }

    public Tile tileAt(Position p) {
        if (!inBounds(p)) throw new IndexOutOfBoundsException("Out of bounds: " + p);
        return grid[p.row()][p.col()];
    }

    public void setTile(Position p, Tile tile) {
        if (!inBounds(p)) throw new IndexOutOfBoundsException("Out of bounds: " + p);
        grid[p.row()][p.col()] = tile;
    }

    public boolean canMoveTo(Position p) {
        return inBounds(p) && tileAt(p) != null && tileAt(p).isWalkable();
    }

    public void openAllGates() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                Tile t = grid[r][c];
                if (t != null && t.type() == TileType.GATE) {
                    t.setGateOpen(true);
                }
            }
        }
    }

}
