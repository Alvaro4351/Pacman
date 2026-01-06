package ijae.xrodria00.model.item;

import ijae.xrodria00.engine.GameEngine;

/**
 * Item that gives the player a key and opens the gate.
 */
public final class KeyItem implements Item {

    @Override
    public void onPickup(GameEngine engine) {
        engine.score().addKey();
        engine.openGates();
    }

    @Override
    public char symbol() {
        return 'K';
    }
}
