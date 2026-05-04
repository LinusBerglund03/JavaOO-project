package se.liu.linbe144_samst822.jumpyroad.tiles;

import se.liu.linbe144_samst822.jumpyroad.GamePanel;

import java.awt.*;


/**
 * Represents a safe, walkable grass tile in the game environment.
 * Players and most entities can move freely across these tiles without penalty.
 */
public class Grass extends AbstractTile
{

    public Grass(final GamePanel gamePanel, final boolean collision, final int x, final int worldY) {
        super(gamePanel, collision, x, worldY);
        tileImage1 = getTileImage("/images/tiles/Grass_V2.png");
    }

}
