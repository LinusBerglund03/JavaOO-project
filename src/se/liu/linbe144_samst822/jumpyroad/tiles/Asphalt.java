package se.liu.linbe144_samst822.jumpyroad.tiles;

import se.liu.linbe144_samst822.jumpyroad.GamePanel;

/** Represents a road surface where vehicles (hazards) typically travel. */
public class Asphalt extends AbstractTile
{
    public Asphalt(final GamePanel gamePanel, final int x, final int worldY) {
	super(gamePanel, x, worldY);

	this.tileType = TileTypes.ASPHALT;
	tileImage1 = getTileImage("/images/tiles/Asphalt.png");
    }
}
