package se.liu.linbe144_samst822.jumpyroad.entities;

import se.liu.linbe144_samst822.jumpyroad.Direction;
import se.liu.linbe144_samst822.jumpyroad.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.EnumMap;
import java.util.Map;

/**
 * The base class for all physical and movable objects in the game.
 * Provides shared fields such as coordinates, dimensions, speed, and
 * sprite animations to be inherited by all specific entities.
 * <p>
 * Crucially, it separates logic from rendering by maintaining an absolute
 * {@code worldCoordinate.y} coordinate for physics and game logic, while calculating a relative
 * {@code screenY} coordinate during the rendering phase based on the camera offset.
 * </p>
 */
public abstract class AbstractEntity
{

    /** The absolute coordinate used for internal logic, physics, and collision. */
    protected Point worldCoordinate;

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
    protected Rectangle hitbox;

    /** A reference to the main engine to access global state and managers. */
    protected GamePanel gamePanel;

    // ------ ANIMATIONS STORAGE
    
    protected Map<Direction, BufferedImage[]> idleAnimations = new EnumMap<>(Direction.class);
    protected Map<Direction, BufferedImage[]> moveAnimations = new EnumMap<>(Direction.class);

    /** The index of the currently displayed frame in the animation array. */
    protected int currentFrameIndex;

    /** Internal counter tracking the number of game loop ticks since the last frame change. */
    protected int spriteTickCounter;

    /** The number of game ticks required before advancing to the next animation frame. */
    protected int animationSpeed;

    /** The current action of the player */
    protected Action playerAction = Action.IDLE;

    protected BufferedImage[] currentAnimation = idleAnimations.get(direction);

    /**
     * Initializes the fundamental attributes shared by all entities.
     * The provided Y-coordinate represents the absolute world coordinate.
     */
    protected AbstractEntity(GamePanel gamePanel, int x, int worldY, final int width, final int height,
			     final int speed, Rectangle hitbox, Direction direction) {
	this.worldCoordinate = new Point(x, worldY);

	this.width = width;
	this.height = height;
	this.speed = speed;
	this.direction = direction;
	this.gamePanel = gamePanel;
	this.hitbox = hitbox;
	this.animationSpeed = GamePanel.FPS / 4;
	tileSize = gamePanel.getTileSize();
    }

    /**
     * Updates the entity's logic, state, and physics.
     * This method is called once per frame by the main game loop prior to rendering.
     */
    public abstract void update();

    /**
     * Logic to compute sprite amination frames
     */
    protected void updateAnimation(){

	switch (playerAction) {
	    case MOVE -> currentAnimation = moveAnimations.get(direction);
	    case null, default -> currentAnimation = idleAnimations.get(direction);
	}


	// Ensure there are frames to animate
	if (currentAnimation== null || currentAnimation.length <= 1) {
	    return;
	}

	spriteTickCounter++;
	if (spriteTickCounter >= animationSpeed) {
	    spriteTickCounter = 0;
	    // Loop back to index 0 if we reach the end of the frame array
	    currentFrameIndex = (currentFrameIndex + 1) % currentAnimation.length;
	}
    }

    protected void setPlayerAction(Action newAction) {
	if (this.playerAction == newAction){
	    return;
	}
	this.playerAction = newAction;
	this.currentFrameIndex = 0;
	this.spriteTickCounter = 0;

	// Set correct animation and animation settings
	switch (newAction){
	    case MOVE: {
		currentAnimation = moveAnimations.get(direction);
		this.animationSpeed = GamePanel.FPS / 8;
		break;
	    }
	    case null, default:{
		currentAnimation = idleAnimations.get(direction);
		this.animationSpeed = GamePanel.FPS / 4;
	    }
	}
    }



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
	screenY = worldCoordinate.y + cameraY;

	g2.setColor(Color.BLACK);

	final int rowOffset = tileSize / 8; // To make entities stand in a row and not "between"
	final int shadeYOffset = rowOffset + 6;
	final int shadeXOffset = tileSize / 4;
	final int shadeWidth = width / 2;
	final int shadeHeight = height / 4;

	g2.fillOval(worldCoordinate.x + shadeXOffset, screenY + height - shadeYOffset, shadeWidth, shadeHeight);

	if (currentAnimation != null && currentAnimation.length > 0) {
	    BufferedImage currentImage = currentAnimation[currentFrameIndex];
	    g2.drawImage(currentImage, worldCoordinate.x, screenY - rowOffset, width, height, null);
	}


    }

    /**
     * Retrieves the current X-coordinate of the entity.
     *
     * @return The X-coordinate in pixels.
     */
    public int getX() {
	return worldCoordinate.x;
    }

    /**
     * Retrieves the current Y-coordinate of the entity.
     *
     * @return The Y-coordinate in pixels.
     */
    public int getWorldY() {
	return worldCoordinate.y;
    }

    public void setDirection(final Direction direction) {
	this.direction = direction;
    }

    public Rectangle getHitbox() {
	return hitbox;
    }
}
