package ijae.xrodria00.model.entity;

import ijae.xrodria00.model.board.Board;
import ijae.xrodria00.model.board.Position;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Ghost entity with a simple movement strategy.
 */
public final class Ghost extends Entity {

    private final Random random = new Random();

    public Ghost(Position start) {
        super(start);
    }

    /**
     * Moves one tile using a simple strategy: choose a random valid direction.
     */
    public void move(Board board) {
        List<Direction> options = new ArrayList<>();
        for (Direction d : Direction.values()) {
            Position next = position().plus(d.dRow(), d.dCol());
            if (board.canMoveTo(next)) options.add(d);
        }
        if (!options.isEmpty()) {
            Direction chosen = options.get(random.nextInt(options.size()));
            setDirection(chosen);
            setPosition(position().plus(chosen.dRow(), chosen.dCol()));
        }
    }
}
