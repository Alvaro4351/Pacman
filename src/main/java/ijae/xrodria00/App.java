package ijae.xrodria00;

import ijae.xrodria00.engine.GameEngine;
import ijae.xrodria00.level.LevelLoader;
import ijae.xrodria00.ui.MainWindow;

import javax.swing.SwingUtilities;
import java.nio.file.Path;

public final class App {

    private App() { }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainWindow window = new MainWindow();

            System.out.println("Working dir = " + System.getProperty("user.dir"));
            System.out.println("Exists level1.txt? " + java.nio.file.Files.exists(java.nio.file.Path.of("level1.txt")));


            // Carga un nivel por defecto (cámbialo a tu ruta o pon uno en resources y cópialo al ejecutar)
            try {
                Path levelPath = Path.of("level1.txt");
                LevelLoader.LoadedLevel lvl = new LevelLoader().load(levelPath);
                GameEngine engine = new GameEngine(lvl.board, lvl.player, lvl.ghosts, lvl.items);
                window.setEngine(engine, levelPath);
            } catch (Exception e) {
                System.out.println("Could not load default level: " + e.getMessage());
            }

            window.showMenu();
            window.setVisible(true);
        });
    }
}
