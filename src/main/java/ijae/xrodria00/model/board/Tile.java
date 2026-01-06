package ijae.xrodria00.model.board;

/**
 * A single tile of the board.
 */
public final class Tile {

    private final TileType type;
    private boolean gateOpen;

    public Tile(TileType type) {
        this.type = type;
        this.gateOpen = false;
    }

    public TileType type() {
        return type;
    }

    /**
     * Gate can be opened when the player has a key.
     */
    public boolean isGateOpen() {
        return gateOpen;
    }

    public void setGateOpen(boolean open) {
        this.gateOpen = open;
    }

    /**
     * Whether entities can walk onto this tile.
     */
    public boolean isWalkable() {
        if (type == TileType.WALL) return false;
        if (type == TileType.GATE) return gateOpen; // gate only walkable if open
        return true;
    }
}
