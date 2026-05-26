package se.liu.linbe144_samst822.jumpyroad.tiles;

import se.liu.linbe144_samst822.jumpyroad.GamePanel;

/**
 * Represents a water hazard tile.
 * Crossing these typically requires the player to navigate using dynamic
 * floating platforms (like logs or lily pads).
 */
public class Water extends AbstractTile
{
    private static final String IMAGE_FILE_PATH = "/images/tiles/Water.png";

    public Water(final GamePanel gamePanel, final int x, final int worldY) {
	super(gamePanel, x, worldY, TileTypes.WATER, IMAGE_FILE_PATH);
    }
}
