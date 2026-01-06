package ijae.xrodria00.ui;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.InputStream;

/**
 * Main menu with background image + custom painted title and styled buttons.
 */
public final class MainMenuPanel extends JPanel {

    private Image background;

    private final JButton playBtn;
    private final JButton quitBtn;

    public MainMenuPanel(Runnable onPlay, Runnable onQuit) {
        setLayout(new GridBagLayout());
        setFocusable(true);

        loadBackground("/images/menu_bg.png");

        playBtn = createNeonButton("PLAY");
        quitBtn = createNeonButton("QUIT");

        playBtn.addActionListener(e -> onPlay.run());
        quitBtn.addActionListener(e -> onQuit.run());

        JPanel box = new JPanel();
        box.setOpaque(false);
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));

        box.add(playBtn);
        box.add(Box.createVerticalStrut(14));
        box.add(quitBtn);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.SOUTH;
        gbc.insets = new Insets(0, 0, 55, 0); // baja los botones un poco
        add(box, gbc);
    }

    private void loadBackground(String resourcePath) {
        try (InputStream is = getClass().getResourceAsStream(resourcePath)) {
            if (is != null) background = ImageIO.read(is);
        } catch (Exception ignored) {
            background = null;
        }
    }

    private JButton createNeonButton(String text) {
        JButton b = new JButton(text);

        b.setFont(new Font("Arial", Font.BOLD, 26));
        b.setForeground(Color.WHITE);

        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setContentAreaFilled(false);
        b.setOpaque(false);

        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(220, 54));
        b.setMaximumSize(new Dimension(220, 54));
        b.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Hover effect
        b.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                b.setForeground(new Color(255, 235, 120));
                b.repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                b.setForeground(Color.WHITE);
                b.repaint();
            }
        });

        return b;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Background
        if (background != null) {
            g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
        } else {
            Graphics2D g2 = (Graphics2D) g;
            GradientPaint gp = new GradientPaint(0, 0, new Color(10, 10, 18),
                    0, getHeight(), new Color(0, 0, 0));
            g2.setPaint(gp);
            g2.fillRect(0, 0, getWidth(), getHeight());
        }

        // Overlay (slight dark tint to make text readable)
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(new Color(0, 0, 0, 90));
        g2.fillRect(0, 0, getWidth(), getHeight());

        // Title
        drawTitle(g2, "PACMAN");

        // Button backplates (neon rounded rectangles behind the Swing buttons)
        drawButtonPlate(g2, playBtn);
        drawButtonPlate(g2, quitBtn);

        g2.dispose();
    }

    private void drawTitle(Graphics2D g2, String title) {
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int fontSize = Math.max(48, getWidth() / 12);
        Font font = new Font("Arial", Font.BOLD, fontSize);
        g2.setFont(font);

        FontMetrics fm = g2.getFontMetrics();
        int x = (getWidth() - fm.stringWidth(title)) / 2;
        int y = Math.max(90, getHeight() / 5);

        // Shadow
        g2.setColor(new Color(0, 0, 0, 180));
        g2.drawString(title, x + 4, y + 4);

        // Glow
        g2.setColor(new Color(60, 180, 255, 170));
        g2.drawString(title, x + 1, y + 1);

        // Main
        g2.setColor(new Color(255, 230, 120));
        g2.drawString(title, x, y);
    }

    private void drawButtonPlate(Graphics2D g2, JButton b) {
        if (!b.isShowing()) return;

        Rectangle r = SwingUtilities.convertRectangle(b.getParent(), b.getBounds(), this);

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int arc = 26;

        // Outer glow
        g2.setColor(new Color(80, 200, 255, 80));
        g2.fillRoundRect(r.x - 6, r.y - 6, r.width + 12, r.height + 12, arc, arc);

        // Inner plate
        g2.setColor(new Color(0, 0, 0, 140));
        g2.fillRoundRect(r.x, r.y, r.width, r.height, arc, arc);

        // Border
        g2.setStroke(new BasicStroke(2f));
        g2.setColor(new Color(120, 220, 255, 170));
        g2.drawRoundRect(r.x, r.y, r.width, r.height, arc, arc);
    }
}
