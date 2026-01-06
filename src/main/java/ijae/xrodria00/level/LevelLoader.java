package ijae.xrodria00.level;

import ijae.xrodria00.model.board.Board;
import ijae.xrodria00.model.board.Position;
import ijae.xrodria00.model.board.Tile;
import ijae.xrodria00.model.board.TileType;
import ijae.xrodria00.model.entity.Ghost;
import ijae.xrodria00.model.entity.Player;
import ijae.xrodria00.model.item.ItemLayer;
import ijae.xrodria00.model.item.KeyItem;
import ijae.xrodria00.model.item.PointItem;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Loads a board and entities from a level text file.
 */
public final class LevelLoader {

    public static final class LoadedLevel {
        public final Board board;
        public final Player player;
        public final List<Ghost> ghosts;
        public final ItemLayer items;

        public LoadedLevel(Board board, Player player, List<Ghost> ghosts, ItemLayer items) {
            this.board = board;
            this.player = player;
            this.ghosts = ghosts;
            this.items = items;
        }
    }

    public LoadedLevel load(Path path) throws IOException, LevelFormatException {
        try (BufferedReader br = Files.newBufferedReader(path)) {

            String header = br.readLine();
            if (header == null) throw new LevelFormatException("Missing header line.");

            String[] parts = header.trim().split("\\s+");
            if (parts.length != 2) throw new LevelFormatException("Header must be: <rows> <cols>");

            int rows, cols;
            try {
                rows = Integer.parseInt(parts[0]);
                cols = Integer.parseInt(parts[1]);
            } catch (NumberFormatException e) {
                throw new LevelFormatException("Rows/cols must be numbers.");
            }

            Board board = new Board(rows, cols);
            ItemLayer items = new ItemLayer();
            List<Ghost> ghosts = new ArrayList<>();
            Player player = null;

            for (int r = 0; r < rows; r++) {
                String line = br.readLine();
                if (line == null) throw new LevelFormatException("Not enough board lines.");
                if (line.length() != cols) throw new LevelFormatException("Line " + (r + 1) + " must have " + cols + " chars.");

                for (int c = 0; c < cols; c++) {
                    char ch = line.charAt(c);
                    Position p = new Position(r, c);

                    switch (ch) {
                        case 'W' -> board.setTile(p, new Tile(TileType.WALL));
                        case 'G' -> board.setTile(p, new Tile(TileType.GATE));
                        case '.' -> board.setTile(p, new Tile(TileType.EMPTY));

                        case 'P' -> {
                            board.setTile(p, new Tile(TileType.EMPTY));
                            if (player != null) throw new LevelFormatException("Multiple players found.");
                            player = new Player(p);
                        }

                        case 'C' -> {
                            board.setTile(p, new Tile(TileType.EMPTY));
                            ghosts.add(new Ghost(p));
                        }

                        case 'K' -> {
                            board.setTile(p, new Tile(TileType.EMPTY));
                            items.put(p, new KeyItem());
                        }

                        case 'o' -> {
                            board.setTile(p, new Tile(TileType.EMPTY));
                            items.put(p, new PointItem(1));
                        }

                        default -> throw new LevelFormatException("Invalid char '" + ch + "' at " + p);
                    }
                }
            }

            if (player == null) throw new LevelFormatException("No player 'P' found.");

            return new LoadedLevel(board, player, ghosts, items);
        }
    }
}
