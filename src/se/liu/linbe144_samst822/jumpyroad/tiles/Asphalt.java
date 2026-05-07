package se.liu.linbe144_samst822.jumpyroad.tiles;

import se.liu.linbe144_samst822.jumpyroad.GamePanel;

/**
 * Represents a fast-moving road surface tile.
 * Acts as the primary spawning ground for vehicle hazards moving horizontally
 * across the screen.
 */
public class Asphalt extends AbstractTile
{
    public Asphalt(final GamePanel gamePanel, final int x, final int worldY) {
	super(gamePanel, x, worldY, TileTypes.ASPHALT);

	tileImage1 = getTileImage("/images/tiles/Asphalt.png");
    }
}
