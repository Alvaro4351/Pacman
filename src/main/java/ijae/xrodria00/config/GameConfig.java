package ijae.xrodria00.config;

/**
 * Centralized configuration values for the game.
 */
public final class GameConfig {

    /** Default delay between steps in milliseconds. */
    public static final int DEFAULT_STEP_DELAY_MS = 250;

    /** Minimum delay allowed (faster game). */
    public static final int MIN_STEP_DELAY_MS = 60;

    /** Maximum delay allowed (slower game). */
    public static final int MAX_STEP_DELAY_MS = 800;

    private GameConfig() { }
}

