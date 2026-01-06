package ijae.xrodria00.model.item;

import ijae.xrodria00.engine.GameEngine;

/**
 * An item placed on the board that can be picked up by the player.
 */
public interface Item {

    /**
     * Applies the item effect to the game.
     */
    void onPickup(GameEngine engine);

    /**
     * Symbol used in level files (e.g., 'o' or 'K').
     */
    char symbol();
}
