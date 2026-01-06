package ijae.xrodria00.model.entity;

import ijae.xrodria00.model.board.Board;
import ijae.xrodria00.model.board.Position;

/**
 * Player entity controlled by user input.
 */
public final class Player extends Entity {

    public Player(Position start) {
        super(start);
    }

    /**
     * Attempts to move one tile in the current direction if possible.
     */
    public void tryMove(Board board) {
        Position next = position().plus(direction().dRow(), direction().dCol());
        if (board.canMoveTo(next)) {
            setPosition(next);
        }
    }
}
