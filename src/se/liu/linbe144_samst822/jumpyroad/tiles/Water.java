package se.liu.linbe144_samst822.jumpyroad.tiles;

import se.liu.linbe144_samst822.jumpyroad.GamePanel;


/** Represents a water hazard that require floating platforms or lillypads to cross. */
public class Water extends AbstractTile
{
    public Water(final GamePanel gamePanel, final int x, final int worldY) {
	super(gamePanel, x, worldY);

	this.tileType = TileTypes.WATER;
	tileImage1 = getTileImage("/images/tiles/Water.png");
    }
}
