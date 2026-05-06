package se.liu.linbe144_samst822.jumpyroad.tiles;


import se.liu.linbe144_samst822.jumpyroad.GamePanel;

/** Represents a non walkable grass tile with a tree. */
public class Tree extends AbstractTile
{
    public Tree(final GamePanel gamePanel, final int x, final int worldY) {
	super(gamePanel, x, worldY);

	this.tileType = TileTypes.TREE;
	tileImage1 = getTileImage("/images/tiles/Tree.png");
    }
}
