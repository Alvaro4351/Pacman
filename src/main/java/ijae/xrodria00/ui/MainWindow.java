package ijae.xrodria00.ui;

import ijae.xrodria00.engine.GameEngine;

import javax.swing.*;
import java.awt.*;
import java.nio.file.Path;
import ijae.xrodria00.level.LevelLoader;


/**
 * Main application window. Switches between menu and game screens.
 */
public final class MainWindow extends JFrame {

    private final CardLayout layout = new CardLayout();
    private final JPanel root = new JPanel(layout);
    private Path currentLevelPath;

    private final MainMenuPanel menuPanel;
    private GameScreen gameScreen; // created when engine exists

    private GameEngine engine;

    public MainWindow() {
        super("Pacman - ijae.xrodria00");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 650);
        setLocationRelativeTo(null);

        menuPanel = new MainMenuPanel(
                this::onPlayClicked,
                this::onQuitClicked
        );

        root.add(menuPanel, "menu");
        setContentPane(root);
    }

    public void setEngine(GameEngine engine, Path levelPath) {
        this.engine = engine;
        this.currentLevelPath = levelPath;
    }

    public void showMenu() {
        layout.show(root, "menu");
        menuPanel.requestFocusInWindow();
    }

    private void onPlayClicked() {
        if (engine == null) {
            JOptionPane.showMessageDialog(this, "No level loaded. Put a level1.txt next to the app or load one.");
            return;
        }

        if (gameScreen == null) {
            gameScreen = new GameScreen(engine, this::showMenu, this::reloadCurrentLevel);
            root.add(gameScreen, "game");
        } else {
            gameScreen.setEngine(engine);
        }

        layout.show(root, "game");
        gameScreen.start();
        gameScreen.requestFocusForGame();
    }

    private void onQuitClicked() {
        dispose();
    }

    public Path getCurrentLevelPath() {
        return currentLevelPath;
    }

    public GameEngine reloadCurrentLevel() throws Exception {
        if (currentLevelPath == null) throw new IllegalStateException("No level path set.");
        LevelLoader.LoadedLevel lvl = new LevelLoader().load(currentLevelPath);
        return new GameEngine(lvl.board, lvl.player, lvl.ghosts, lvl.items);
    }
}
