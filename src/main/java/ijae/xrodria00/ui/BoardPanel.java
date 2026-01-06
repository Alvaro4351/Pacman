package ijae.xrodria00.ui;

import ijae.xrodria00.engine.GameEngine;
import ijae.xrodria00.model.board.Board;
import ijae.xrodria00.model.board.Position;
import ijae.xrodria00.model.board.Tile;
import ijae.xrodria00.model.board.TileType;
import ijae.xrodria00.model.entity.Ghost;
import ijae.xrodria00.model.item.ItemLayer;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Renders the board and entities.
 */
public final class BoardPanel extends JPanel {

    private GameEngine engine;
    private final SpriteStore sprites = new SpriteStore();

    public BoardPanel(GameEngine engine) {
        this.engine = engine;
        setBackground(Color.BLACK);
    }

    public void setEngine(GameEngine engine) {
        this.engine = engine;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (engine == null) return;

        Board board = engine.board();
        ItemLayer items = engine.items();

        int rows = board.rows();
        int cols = board.cols();

        int cellW = getWidth() / cols;
        int cellH = getHeight() / rows;
        int cell = Math.min(cellW, cellH);

        int offsetX = (getWidth() - cols * cell) / 2;
        int offsetY = (getHeight() - rows * cell) / 2;

        // Tiles
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                Position p = new Position(r, c);
                Tile t = board.tileAt(p);

                int x = offsetX + c * cell;
                int y = offsetY + r * cell;

                if (t.type() == TileType.WALL) {
                    g.setColor(new Color(30, 30, 120));
                    g.fillRect(x, y, cell, cell);
                } else if (t.type() == TileType.GATE) {
                    g.setColor(t.isGateOpen() ? new Color(0, 180, 0) : new Color(180, 0, 0));
                    g.fillRect(x, y, cell, cell);
                } else {
                    g.setColor(new Color(15, 15, 15));
                    g.fillRect(x, y, cell, cell);
                }

                g.setColor(new Color(0, 0, 0, 60));
                g.drawRect(x, y, cell, cell);
            }
        }

        // Items (sin lambda)
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                Position p = new Position(r, c);
                var opt = items.get(p);
                if (opt.isEmpty()) continue;

                var item = opt.get();
                int x = offsetX + c * cell;
                int y = offsetY + r * cell;

                if (item.symbol() == 'o') {
                    g.setColor(Color.WHITE);
                    int s = Math.max(4, cell / 6);
                    g.fillOval(x + cell / 2 - s / 2, y + cell / 2 - s / 2, s, s);
                } else if (item.symbol() == 'K') {
                    g.setColor(Color.YELLOW);
                    int s = Math.max(8, cell / 3);
                    g.fillRect(x + cell / 2 - s / 2, y + cell / 2 - s / 2, s, s);
                }
            }
        }

        // Player sprite
        drawSpriteOrFallback(g, sprites.pacman(), engine.player().position(), offsetX, offsetY, cell, Color.YELLOW);

        // Ghost sprites (repiten si hay más)
        List<Image> ghostSprites = sprites.ghosts();
        int i = 0;
        for (Ghost ghost : engine.ghosts()) {
            Image img = ghostSprites.isEmpty() ? null : ghostSprites.get(i % ghostSprites.size());
            drawSpriteOrFallback(g, img, ghost.position(), offsetX, offsetY, cell, Color.PINK);
            i++;
        }

        // HUD
        g.setColor(Color.WHITE);
        g.drawString("Score: " + engine.score().score() + "   Keys: " + engine.score().keys(), 10, 20);
        g.drawString("State: " + engine.state(), 10, 40);
    }

    private void drawSpriteOrFallback(Graphics g, Image img, Position p, int ox, int oy, int cell, Color fallback) {
        int x = ox + p.col() * cell;
        int y = oy + p.row() * cell;

        int pad = Math.max(2, cell / 10);
        int w = cell - 2 * pad;
        int h = cell - 2 * pad;

        if (img != null) {
            g.drawImage(img, x + pad, y + pad, w, h, this);
        } else {
            // fallback si no carga la imagen
            g.setColor(fallback);
            g.fillOval(x + pad, y + pad, w, h);
        }
    }
}
