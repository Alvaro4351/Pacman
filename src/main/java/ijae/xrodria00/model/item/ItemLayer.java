package ijae.xrodria00.model.item;

import ijae.xrodria00.model.board.Position;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Stores items placed on positions of the board.
 */
public final class ItemLayer {

    private final Map<Position, Item> items = new HashMap<>();

    public void put(Position p, Item item) {
        if (p == null || item == null) throw new IllegalArgumentException("null");
        items.put(p, item);
    }

    public Optional<Item> get(Position p) {
        return Optional.ofNullable(items.get(p));
    }

    public void remove(Position p) {
        items.remove(p);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}
