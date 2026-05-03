package se.liu.linbe144_samst822.jumpyroad.tiles;

import se.liu.linbe144_samst822.jumpyroad.GamePanel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

/**
 * Represents a safe, walkable grass tile in the game environment.
 * Players and most entities can move freely across these tiles without penalty.
 */
public class Grass extends AbstractTile
{
    private BufferedImage grassImage1 = null;

    public Grass(final GamePanel gamePanel, final boolean collision, final int x, final int y) {
        super(gamePanel, collision, x, y);
        getTileImage();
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
    @Override public void draw(final Graphics g) {
        Graphics2D g2 = (Graphics2D) g;

        g2.drawImage(grassImage1, x, y, tileScale, tileScale, null);
    }


    /**
     * {@inheritDoc}
     * <p>
     * Specifically loads the "Grass_V2.png" sprite from the resource directory.
     * </p>
     */
    @Override public void getTileImage() {
        try {
            grassImage1 = ImageIO.read(getClass().getResourceAsStream("/images/tiles/Grass_V2.png"));
        } catch(IOException e) {
            e.printStackTrace();
        }
    }
}
