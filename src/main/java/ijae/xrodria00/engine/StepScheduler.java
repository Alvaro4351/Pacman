package ijae.xrodria00.engine;

import ijae.xrodria00.config.GameConfig;

import javax.swing.Timer;

/**
 * Schedules engine steps using a Swing Timer.
 */
public final class StepScheduler {

    private final Timer timer;

    public StepScheduler(GameEngine engine, Runnable onAfterStep) {
        int delay = GameConfig.DEFAULT_STEP_DELAY_MS;
        this.timer = new Timer(delay, e -> {
            engine.step();
            if (onAfterStep != null) onAfterStep.run();
        });
        timer.setInitialDelay(delay);
    }

    public void start() { timer.start(); }
    public void stop() { timer.stop(); }

    public void setDelayMs(int delayMs) {
        int clamped = Math.max(GameConfig.MIN_STEP_DELAY_MS,
                Math.min(GameConfig.MAX_STEP_DELAY_MS, delayMs));
        timer.setDelay(clamped);
        timer.setInitialDelay(clamped);
    }

    public int getDelayMs() { return timer.getDelay(); }
}
