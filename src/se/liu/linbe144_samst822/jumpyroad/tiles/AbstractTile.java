package se.liu.linbe144_samst822.jumpyroad.tiles;

import se.liu.linbe144_samst822.jumpyroad.GamePanel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

/**
 * The base class for all environment tiles in the game.
 * Provides shared properties such as coordinates, collision state,
 * and scaling metrics used by all specific tile types.
 */
public abstract class AbstractTile implements Tile
{
    protected int x;
    protected int worldY;
    protected int screenY;

    protected GamePanel gamePanel;
    protected int tileScale;

    protected TileTypes tileType;
    protected BufferedImage tileImage1 = null;

    protected AbstractTile(GamePanel gamePanel, final int x, final int worldY, TileTypes tileType) {
	this.gamePanel = gamePanel;
	this.tileScale = gamePanel.getTileSize();
	this.x = x;
	this.worldY = worldY;
	this.tileType = tileType;
    }

    @Override public void draw(final Graphics g, final int cameraY) {
	Graphics2D g2 = (Graphics2D) g;

	screenY = worldY + cameraY;

	g2.drawImage(tileImage1, x, screenY, tileScale, tileScale, null);
    }

    @Override public BufferedImage getTileImage(String filePath) {
	BufferedImage image = null;
	try {
	    image = ImageIO.read(getClass().getResourceAsStream(filePath));
	} catch(IOException e) {
	    e.printStackTrace();
	}
	return image;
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
    public int getWorldY() {
	return worldY;
    }

    @Override public TileTypes getTileType() {
	return tileType;
    }

    @Override public boolean isCollision() {
	return tileType.isCollision();
    }
}
