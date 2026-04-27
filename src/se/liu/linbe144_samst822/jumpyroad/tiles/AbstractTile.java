package se.liu.linbe144_samst822.jumpyroad.tiles;

import se.liu.linbe144_samst822.jumpyroad.GamePanel;

public abstract class AbstractTile implements Tile
{
    protected boolean collision;
    protected int x;
    protected int y;
    protected int tileScale = GamePanel.getTileSize();

    protected AbstractTile(final boolean collision, final int x, final int y) {
	this.collision = collision;
    }

    @Override public int getX() {
	return x;
    }

    @Override public int getY() {
	return y;
    }
}
