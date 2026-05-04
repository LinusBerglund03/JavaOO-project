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

    /**
     * {@inheritDoc}
     * <p>
     * For the Grass tile, this method draws the specific green grass sprite,
     * automatically scaling it to the current tile size.
     * </p>
     *
     * @param g {@inheritDoc}
     */
    @Override public void draw(final Graphics g, int cameraY) {
        Graphics2D g2 = (Graphics2D) g;

        screenY = worldY + cameraY;

        g2.drawImage(tileImage1, x, screenY, tileScale, tileScale, null);
    }


    /**
     * {@inheritDoc}
     * <p>
     * Specifically loads the "Grass_V2.png" sprite from the resource directory.
     * </p>
     */

}
