package ijae.xrodria00.engine;

/**
 * Tracks score and key possession.
 */
public final class ScoreTracker {

    private int score;
    private int keys;

    public int score() { return score; }
    public int keys() { return keys; }

    public void addScore(int points) {
        if (points < 0) throw new IllegalArgumentException("points < 0");
        score += points;
    }

    public void addKey() {
        keys++;
    }

    public boolean hasKey() {
        return keys > 0;
    }

    public void useOneKey() {
        if (keys <= 0) return;
        keys--;
    }
}
