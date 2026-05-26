package se.liu.linbe144_samst822.jumpyroad.tiles;

import se.liu.linbe144_samst822.jumpyroad.GamePanel;


/**
 * Represents a safe, walkable grass tile in the game environment.
 * Players and most entities can move freely across these tiles without penalty.
 */
public class Grass extends AbstractTile
{
    private static final String IMAGE_FILE_PATH = "/images/tiles/Grass.png";

    public Grass(final GamePanel gamePanel, final int x, final int worldY) {
        super(gamePanel, x, worldY, TileTypes.GRASS, IMAGE_FILE_PATH);
    }
}
