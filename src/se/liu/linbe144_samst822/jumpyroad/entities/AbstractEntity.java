package se.liu.linbe144_samst822.jumpyroad.entities;

import se.liu.linbe144_samst822.jumpyroad.Direction;
import se.liu.linbe144_samst822.jumpyroad.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;
/**
 * The base class for all physical and movable objects in the game.
 * Provides shared fields such as coordinates, dimensions, speed, and
 * sprite animations to be inherited by all specific entities.
 * <p>
 * Crucially, it separates logic from rendering by maintaining an absolute
 * {@code worldY} coordinate for physics and game logic, while calculating a relative
 * {@code screenY} coordinate during the rendering phase based on the camera offset.
 * </p>
 */
public abstract class AbstractEntity
{
    /** The absolute X-coordinate used for internal logic, physics, and collision. */
    protected int x;

    /** The absolute Y-coordinate used for internal logic, physics, and collision. */
    protected int worldY;

    /** The relative Y-coordinate calculated dynamically for rendering on the screen. */
    protected int screenY;

    /** The dimensions of the entity in pixels. */
    protected int width, height;

    /** The movement speed of the entity in pixels per frame. */
    protected int speed;

    /** A cached reference to the game panel's tile size for scaling. */
    protected int tileSize;

    /** The current facing direction determining which sprite to render and which way to move. */
    protected Direction direction;

    /** The physical bounding box used to calculate intersections and collisions. */
    protected Rectangle hitbox = null;

    // Sprite animation frames
    protected BufferedImage up1 = null, up2 = null, down1 = null, down2 = null,
	    right1 = null, right2 = null, left1 = null, left2 = null;

    /** The specific sprite frame currently being rendered to the screen. */
    protected BufferedImage currentImage = null;

    /** A reference to the main engine to access global state and managers. */
    protected GamePanel gamePanel;

    /**
     * Initializes the fundamental attributes shared by all entities.
     * The provided Y-coordinate represents the absolute world coordinate.
     */
    protected AbstractEntity(GamePanel gamePanel, int x, int worldY, final int width, final int height, final int speed) {
	this.x = x;
	this.worldY = worldY;
	this.width = width;
	this.height = height;
	this.speed = speed;
	this.direction = Direction.RIGHT;
	this.gamePanel = gamePanel;
	tileSize = gamePanel.getTileSize();
    }

    /**
     * Updates the entity's logic, state, and physics.
     * This method is called once per frame by the main game loop prior to rendering.
     */
    public abstract void update();

    /**
     * Renders the entity's visual representation onto the game screen.
     * Dynamically translates the entity's absolute {@code worldY} into a relative
     * {@code screenY} based on the current camera offset.
     *
     * @param g The Graphics object used to draw to the panel.
     * @param cameraY The current Y-offset of the camera for scrolling compensation.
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

	g2.drawImage(currentImage, x, screenY, tileSize, tileSize, null);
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
