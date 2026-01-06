package ijae.xrodria00.model.item;

import ijae.xrodria00.engine.GameEngine;

/**
 * Item that increases the score when picked up.
 */
public final class PointItem implements Item {

    private final int points;

    public PointItem(int points) {
        if (points <= 0) throw new IllegalArgumentException("points must be > 0");
        this.points = points;
    }

    @Override
    public void onPickup(GameEngine engine) {
        engine.score().addScore(points);
    }

    @Override
    public char symbol() {
        return 'o';
    }
}
