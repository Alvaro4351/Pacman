package ijae.xrodria00.engine;

import ijae.xrodria00.model.board.Board;
import ijae.xrodria00.model.board.TileType;
import ijae.xrodria00.model.entity.Ghost;
import ijae.xrodria00.model.entity.Player;
import ijae.xrodria00.model.item.Item;
import ijae.xrodria00.model.item.ItemLayer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Runs the game logic in discrete steps.
 */
public final class GameEngine {

    private final Board board;
    private final Player player;
    private final List<Ghost> ghosts;
    private final ItemLayer items;

    private final ScoreTracker scoreTracker = new ScoreTracker();
    private GameState state = GameState.RUNNING;

    public GameEngine(Board board, Player player, List<Ghost> ghosts, ItemLayer items) {
        this.board = board;
        this.player = player;
        this.ghosts = new ArrayList<>(ghosts);
        this.items = items;
    }

    public Board board() { return board; }
    public Player player() { return player; }
    public List<Ghost> ghosts() { return Collections.unmodifiableList(ghosts); }
    public ItemLayer items() { return items; }
    public ScoreTracker score() { return scoreTracker; }
    public GameState state() { return state; }

    /**
     * Opens all gates on the board (used by KeyItem).
     */
    public void openGates() {
        board.openAllGates();
    }

    /**
     * Executes a single game step.
     */
    public void step() {
        if (state != GameState.RUNNING) return;

        // 1) Move player
        player.tryMove(board);

        // 2) Pickup item if present
        items.get(player.position()).ifPresent(item -> pickup(item));

        // 3) Move ghosts
        for (Ghost g : ghosts) {
            g.move(board);
        }

        // 4) Check collision with ghosts
        for (Ghost g : ghosts) {
            if (g.position().equals(player.position())) {
                state = GameState.LOST;
                printFinalScore();
                return;
            }
        }

        // 5) Check win (player on an open gate)
        if (board.tileAt(player.position()).type() == TileType.GATE
                && board.tileAt(player.position()).isGateOpen()) {
            state = GameState.WON;
            printFinalScore();
        }
    }

    private void pickup(Item item) {
        item.onPickup(this);
        items.remove(player.position());
    }

    private void printFinalScore() {
        System.out.println("Final score: " + scoreTracker.score());
    }
}
