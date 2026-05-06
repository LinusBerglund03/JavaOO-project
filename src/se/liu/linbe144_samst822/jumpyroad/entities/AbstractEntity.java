package se.liu.linbe144_samst822.jumpyroad.entities;

import se.liu.linbe144_samst822.jumpyroad.Direction;
import se.liu.linbe144_samst822.jumpyroad.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;
/**
 * The base class for all physical and movable objects in the game.
 * Provides shared fields such as coordinates, dimensions, speed, and
 * sprite animations to be inherited by all specific entities.
 */
public abstract class AbstractEntity
{
    protected int x, worldY, screenY, width, height, speed, tileScale;

    protected Direction direction;

    protected Rectangle hitbox = null;

    protected BufferedImage up1 = null, up2 = null, down1 = null, down2 = null,
	    right1 = null, right2 = null, left1 = null, left2 = null;

    protected BufferedImage currentImage = null;

    protected GamePanel gamePanel;

    /**
     * Initializes the fundamental attributes shared by all entities.
     */
    protected AbstractEntity(GamePanel gamePanel, int x, int worldY, final int width, final int height, final int speed) {
	this.x = x;
	this.worldY = worldY;
	this.width = width;
	this.height = height;
	this.speed = speed;
	this.direction = Direction.RIGHT;
	this.gamePanel = gamePanel;
	tileScale = gamePanel.getTileSize();
    }

    /**
     * Updates the entity's logic, state, and physics.
     * This method is called once per frame by the main game loop.
     */
    public abstract void update();

    /**
     * Renders the entity's visual representation onto the game screen.
     *
     * @param g The Graphics object used to draw to the panel.
     */
    public void draw(Graphics g, int cameraY){
	Graphics2D g2 = (Graphics2D) g;
	switch(direction){
	    case UP:
		currentImage = up1;
		break;
	    case DOWN:
		currentImage = down1;
		break;
	    case RIGHT:
		currentImage = right1;
		break;
	    case LEFT:
		currentImage = left1;
		break;
	}

	screenY = worldY + cameraY;

	g2.drawImage(currentImage, x, screenY, tileScale, tileScale, null);
    }

    /**
     * Retrieves the current X-coordinate of the entity.
     *
     * @return The X-coordinate in pixels.
     */
    public int getX() {
	return x;
    }

    /**
     * Retrieves the current Y-coordinate of the entity.
     *
     * @return The Y-coordinate in pixels.
     */
    public int getWorldY() {
	return worldY;
    }
}
