package se.liu.linbe144_samst822.jumpyroad.tiles;

import se.liu.linbe144_samst822.jumpyroad.GamePanel;

/**
 * The base class for all environment tiles in the game.
 * Provides shared properties such as coordinates, collision state,
 * and scaling metrics used by all specific tile types.
 */
public abstract class AbstractTile implements Tile
{
    protected boolean collision;
    protected int x;
    protected int y;

    protected GamePanel gamePanel;
    protected int tileScale;

    protected AbstractTile(GamePanel gamePanel, final boolean collision, final int x, final int y) {
	this.gamePanel = gamePanel;
	this.tileScale = gamePanel.getTileSize();
	this.collision = collision;
	this.x = x;
	this.y = y;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getX() {
	return x;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getY() {
	return y;
    }
}
