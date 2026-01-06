package ijae.xrodria00.ui;

import ijae.xrodria00.engine.GameEngine;
import ijae.xrodria00.model.entity.Direction;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * Translates keyboard input into player direction changes.
 */
public final class InputController extends KeyAdapter {

    private final GameEngine engine;

    public InputController(GameEngine engine) {
        this.engine = engine;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        Direction d = switch (e.getKeyCode()) {
            case KeyEvent.VK_UP -> Direction.UP;
            case KeyEvent.VK_DOWN -> Direction.DOWN;
            case KeyEvent.VK_LEFT -> Direction.LEFT;
            case KeyEvent.VK_RIGHT -> Direction.RIGHT;
            default -> null;
        };
        if (d != null) {
            engine.player().setDirection(d);
        }
    }
}
