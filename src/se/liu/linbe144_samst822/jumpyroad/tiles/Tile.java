package se.liu.linbe144_samst822.jumpyroad.tiles;

import java.awt.*;
import java.awt.image.BufferedImage;

/**
 * Defines the fundamental contract for all background and environment
 * tiles within the game grid.
 */
public interface Tile
{
    /**
     * Retrieves the X-coordinate of the tile on the game screen.
     *
     * @return The X-coordinate in pixels.
     */
    int getX();

    /**
     * Retrieves the Y-coordinate of the tile on the game screen.
     *
     * @return The Y-coordinate in pixels.
     */
    int getWorldY();

    /**
     * Renders the tile's visual representation onto the game screen.
     *
     * @param g The Graphics object used to draw to the panel.
     */
    void draw(Graphics g, int cameraY);

    TileTypes getTileType();

    /**
     * Loads the specific image or sprite required to render this tile.
     * This should typically be called during the tile's initialization.
     */
    BufferedImage getTileImage(String filePath);

    boolean isCollision();
}
