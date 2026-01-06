package ijae.xrodria00.ui;

import javax.imageio.ImageIO;
import java.awt.Image;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * Loads and stores sprites from resources.
 */
public final class SpriteStore {

    private final Image pacman;
    private final List<Image> ghosts;

    public SpriteStore() {
        pacman = load("/images/pacman.png");
        ghosts = new ArrayList<>();
        ghosts.add(load("/images/redGhost.png"));
        ghosts.add(load("/images/greenGhost.png"));
        ghosts.add(load("/images/purpleGhost.png"));
    }

    public Image pacman() { return pacman; }
    public List<Image> ghosts() { return ghosts; }

    private Image load(String path) {
        try (InputStream is = getClass().getResourceAsStream(path)) {
            if (is == null) return null;
            return ImageIO.read(is);
        } catch (Exception e) {
            return null;
        }
    }
}
