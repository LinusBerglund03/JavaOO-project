package se.liu.linbe144_samst822.jumpyroad.tiles;


import se.liu.linbe144_samst822.jumpyroad.GamePanel;

/**
 * Represents a solid obstacle (tree) that blocks player movement.
 * Generated within forest segments and along the borders of the starting area.
 */
public class Tree extends AbstractTile
{
    public Tree(final GamePanel gamePanel, final int x, final int worldY) {
	super(gamePanel, x, worldY, TileTypes.TREE);

	tileImage1 = getTileImage("/images/tiles/Tree.png");
    }
}
