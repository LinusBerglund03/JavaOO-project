package se.liu.linbe144_samst822.jumpyroad.entities;

import se.liu.linbe144_samst822.jumpyroad.Direction;
import se.liu.linbe144_samst822.jumpyroad.GamePanel;
import se.liu.linbe144_samst822.jumpyroad.tiles.TileTypes;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.IOException;

/**
 * Represents the player-controlled character (Duckee) in the game.
 * Handles the logic for grid-based movement (jumping), hitbox
 * management, rendering the correct directional sprites, and tracking progress.
 * <p>
 * Coordinates directly with the {@link LevelManager} to validate movement
 * intentions against the physical world geometry before executing a jump.
 * </p>
 */
public class Player extends AbstractEntity implements Movable
{
    /*
    Should be able to move in all directions
     */

    /** Indicates if the player is currently interpolating (sliding) between grid tiles.
     * Blocks further input until the movement is complete.
     */
    private boolean isJumping = false;

    /** The exact world coordinates the player is attempting to reach during a jump. */
    private int targetX, targetY;

    /** An internal tick counter used to regulate how fast sprite animation frames swap. */
    private int spriteCounter = 0;

    /** Tracks the furthest absolute row the player has reached, used to calculate the score. */
    private int highestRow = 0;

    /** The absolute world-Y coordinate where the player originally spawned, acting as the score baseline. */
    private int startingY;


    public Player(GamePanel gamePanel, final int x, final int y, final int width, final int height, final int speed) {
	super(gamePanel, x, y, width, height, speed);
	startingY = y;

	this.hitbox = new Rectangle(x, y, tileSize, tileSize); // temporary untill hitbox handling is implemented

	getPlayerImage();
    }

    /**
     * Loads the visual sprites (images) for all directional movement states
     * from the project's resource folder.
     */
    public void getPlayerImage() {

	try {

	    up1 = ImageIO.read(getClass().getResourceAsStream("/images/duckee/yellow/packed_animations/png_sequence/duckee_animations1.png"));
	    up2 = ImageIO.read(getClass().getResourceAsStream("/images/duckee/yellow/packed_animations/png_sequence/duckee_animations1.png"));
	    down1 = ImageIO.read(getClass().getResourceAsStream("/images/duckee/yellow/packed_animations/png_sequence/duckee_animations1.png"));
	    down2 = ImageIO.read(getClass().getResourceAsStream("/images/duckee/yellow/packed_animations/png_sequence/duckee_animations1.png"));
	    right1 = ImageIO.read(getClass().getResourceAsStream("/images/duckee/yellow/packed_animations/png_sequence/duckee_animations1.png"));
	    right2 = ImageIO.read(getClass().getResourceAsStream("/images/duckee/yellow/packed_animations/png_sequence/duckee_animations1.png"));
	    left1 = ImageIO.read(getClass().getResourceAsStream("/images/duckee/yellow/packed_animations/png_sequence/duckee_animations1.png"));
	    left2 = ImageIO.read(getClass().getResourceAsStream("/images/duckee/yellow/packed_animations/png_sequence/duckee_animations1.png"));

	} catch(IOException e) {
	    e.printStackTrace();
	}
    }

    /**
     * {@inheritDoc}
     * <p>
     * The Player's update cycle manages the smooth sliding animation
     * between grid tiles during a jump. It also synchronizes the hitbox,
     * updates the player's high score based on forward progression, and includes
     * a fail-safe to prevent grid misalignment.
     * </p>
     */
    @Override public void update() {
	if (gamePanel.isGameOver()){
	    return;
	}
	// Movement animation
	if (isJumping){
	    // Check if we are close enough to snap to the target grid coordinates
	    if (Math.abs(worldY - targetY) <= speed && Math.abs(x - targetX) <= speed){
		worldY = targetY;
		x = targetX;
		isJumping = false;
	    }
	    // Otherwise move as normal
	    else{
		switch (direction){
		    case UP 	-> worldY -= speed;
		    case DOWN 	-> worldY += speed;
		    case LEFT 	-> x -= speed;
		    case RIGHT 	-> x += speed;
		    case null, default -> System.out.println("Error: player.update.switch");
		}
	    }
	    // Collision handler for tiles without collision but with events (water)
	    TileTypes currentTile = gamePanel.getLevelManager().getTileTypeAt(this.x, this.worldY);
	    System.out.println(currentTile);
	    switch (currentTile){
		case WATER: {
		    gamePanel.gameOver("Player jumped in water!");
		    break;
		}
		case null, default:{
		    break;
		}
	    }
	}

	// Keeping hitbox at players location
	hitbox.x = this.x;
	hitbox.y = this.worldY;

	//System.out.println(gamePanel.getLevelManager().getTileTypeAt(this.x, this.worldY));

	// Incase a bug appears
	if (!isJumping && ((x % tileSize != 0) || (worldY % tileSize != 0))){
	    System.out.println("Bugg");
	    System.out.println("tileScale = " + tileSize);
	    System.out.println("isJumping = " + isJumping);
	    System.out.println("x = " + x);
	    System.out.println("targetX = " + targetX);
	    System.out.println("y = " + worldY);
	    System.out.println("targetY = " + targetY);
	    System.out.println("speed = " + speed);
	    System.exit(1);
	}
    }
    /**
     * {@inheritDoc}
     * <p>
     * For the Player, this method calculates the intended target X and absolute target
     * World-Y coordinates. It queries the {@code LevelManager} to ensure the destination
     * tile is not blocked before initiating the jump. Input is ignored if the player
     * is already mid-jump.
     * </p>
     *
     * @param dir The Direction the player intends to jump.
     */
    @Override public void move(final Direction dir) {
	// Initiate movment and start the jump to that tile,
	// calls update to smoothly move it there
	if (isJumping) {return;}

	int nextX = x;
	int nextY = worldY;

	switch (dir){

	    case LEFT:{
		nextX = x - tileSize;
		break;
	    }
	    case RIGHT: {
		nextX = x + tileSize;
		break;
	    }
	    case UP: {
		nextY = worldY - tileSize;
		break;
	    }
	    case DOWN: {
		nextY = worldY + tileSize;
		break;
	    }
	}

	// Tile is blocked
	if (gamePanel.getLevelManager().isTileBlocked(nextX,nextY)){
	    this.direction = dir;
	} else{
	    targetX = nextX;
	    targetY = nextY;
	    this.direction = dir;
	    isJumping = true;
	}
    }

    public int getStartingY() {
	return startingY;
    }

    public boolean getIsJumping() {
	return isJumping;
    }
}
