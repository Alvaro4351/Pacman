package ijae.xrodria00.ui;

import ijae.xrodria00.config.GameConfig;
import ijae.xrodria00.engine.GameEngine;
import ijae.xrodria00.engine.StepScheduler;

import javax.swing.*;
import java.awt.*;

/**
 * Game screen: board rendering + controls.
 */
public final class GameScreen extends JPanel {

    private GameEngine engine;
    private final BoardPanel boardPanel;
    private StepScheduler scheduler;

    private final InputController input;

    private final Runnable onBackToMenu;
    private final RestartProvider restartProvider;

    /**
     * Provides a fresh GameEngine when restart is requested.
     */
    public interface RestartProvider {
        GameEngine restart() throws Exception;
    }

    public GameScreen(GameEngine engine, Runnable onBackToMenu, RestartProvider restartProvider) {
        setLayout(new BorderLayout());
        this.engine = engine;
        this.onBackToMenu = onBackToMenu;
        this.restartProvider = restartProvider;

        boardPanel = new BoardPanel(engine);
        add(boardPanel, BorderLayout.CENTER);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton back = new JButton("Menu");
        JButton restart = new JButton("Restart");

        top.add(back);
        top.add(restart);

        top.add(new JLabel("Speed:"));
        JSlider speed = new JSlider(1, 10, 5);
        speed.setPreferredSize(new Dimension(240, 40));
        speed.setMajorTickSpacing(1);
        speed.setPaintTicks(true);
        top.add(speed);

        add(top, BorderLayout.NORTH);

        // input
        input = new InputController(this.engine);
        boardPanel.setFocusable(true);
        boardPanel.addKeyListener(input);

        // scheduler (create once)
        scheduler = createScheduler();

        // listeners
        back.addActionListener(e -> {
            stop();
            onBackToMenu.run();
        });

        restart.addActionListener(e -> doRestart());

        speed.addChangeListener(e -> {
            int v = speed.getValue(); // 1..10
            int min = GameConfig.MIN_STEP_DELAY_MS;
            int max = GameConfig.MAX_STEP_DELAY_MS;
            int delay = max - (v - 1) * (max - min) / 9; // invert
            scheduler.setDelayMs(delay);
        });
    }

    private StepScheduler createScheduler() {
        return new StepScheduler(engine, () -> {
            boardPanel.repaint();
            // si termina, paramos
            if (engine.state() != null && engine.state().toString().equals("WON")
                    || engine.state() != null && engine.state().toString().equals("LOST")) {
                stop();
            }
        });
    }

    private void doRestart() {
        try {
            stop();
            GameEngine fresh = restartProvider.restart();
            setEngine(fresh);
            scheduler = createScheduler();
            start();
            requestFocusForGame();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Restart failed: " + ex.getMessage());
        }
    }

    public void setEngine(GameEngine newEngine) {
        this.engine = newEngine;
        boardPanel.setEngine(newEngine);
        // refresca el input para apuntar al engine nuevo
        boardPanel.removeKeyListener(input);
        InputController newInput = new InputController(newEngine);
        boardPanel.addKeyListener(newInput);
    }

    public void start() { scheduler.start(); }
    public void stop() { scheduler.stop(); }

    public void requestFocusForGame() {
        SwingUtilities.invokeLater(boardPanel::requestFocusInWindow);
    }
}
