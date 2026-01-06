package ijae.xrodria00.model.entity;

import ijae.xrodria00.model.board.Position;

/**
 * Base class for movable entities.
 */
public abstract class Entity {

    private Position position;
    private Direction direction;

    protected Entity(Position start) {
        this.position = start;
        this.direction = Direction.LEFT;
    }

    public Position position() { return position; }
    public Direction direction() { return direction; }

    public void setDirection(Direction direction) {
        if (direction == null) throw new IllegalArgumentException("direction is null");
        this.direction = direction;
    }

    protected void setPosition(Position position) {
        this.position = position;
    }
}
