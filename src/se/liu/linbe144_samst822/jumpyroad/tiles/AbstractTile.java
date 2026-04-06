package se.liu.linbe144_samst822.jumpyroad.tiles;

public abstract class AbstractTile implements Tile
{
    protected boolean collision;
    protected int x;
    protected int y;

    protected AbstractTile(final boolean collision) {
	this.collision = collision;
    }

    @Override public int getX() {
	return x;
    }

    @Override public int getY() {
	return y;
    }
}
