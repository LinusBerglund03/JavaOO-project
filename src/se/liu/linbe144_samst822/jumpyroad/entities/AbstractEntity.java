package se.liu.linbe144_samst822.jumpyroad.entities;

import se.liu.linbe144_samst822.jumpyroad.Direction;

import java.awt.*;
import java.awt.image.BufferedImage;
/**
 * The base class for all physical and movable objects in the game.
 * Provides shared fields such as coordinates, dimensions, speed, and
 * sprite animations to be inherited by all specific entities.
 */
public abstract class AbstractEntity
{
    protected int x, y, width, height, speed;
    protected Direction direction ; // To be used later for player direction when drawing
    protected Rectangle hitbox;
    public BufferedImage up1, up2, down1, down2, right1, right2, left1, left2;

    /**
     * Initializes the fundamental attributes shared by all entities.
     */
    protected AbstractEntity(final int x, final int y, final int width, final int height, final int speed) {
	this.x = x;
	this.y = y;
	this.width = width;
	this.height = height;
	this.speed = speed;
	this.direction = Direction.RIGHT;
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
    public abstract void draw(Graphics g);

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
    public int getY() {
	return y;
    }
}
