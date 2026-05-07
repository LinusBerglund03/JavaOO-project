package se.liu.linbe144_samst822.jumpyroad.entities;

import se.liu.linbe144_samst822.jumpyroad.Direction;
import se.liu.linbe144_samst822.jumpyroad.GamePanel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.IOException;


/**
 * Represents the player-controlled character in the game.
 * Handles the logic for grid-based movement (jumping), hitbox
 * management, and rendering the correct directional sprites.
 */
public class Player extends AbstractEntity implements Movable
{
    /*
    Should be able to move in all directions
     */

    private boolean isJumping = false;
    private int targetX, targetY;
    private int spriteCounter = 0;

    // For counting highscore
    private int highestRow = 0;
    private int startingY; // Y value where player is spawned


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
     * between grid tiles during a jump. It also synchronizes the hitbox
     * and includes a fail-safe to prevent grid misalignment.
     * </p>
     */
    @Override public void update() {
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
	}

	// Keeping hitbox at players location
	hitbox.x = this.x;
	hitbox.y = this.worldY;

	// Keep scoring system updated
	final int currentRow = Math.abs((worldY - startingY)) / tileSize;
	if (currentRow >= highestRow) {
	    highestRow = currentRow;
	}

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
     * For the Player, this method triggers a grid-based jump animation in update().
     * It calculates the target X and Y coordinates. Input is ignored
     * if the player is already mid-jump.
     * </p>
     *
     * @param dir {@inheritDoc}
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

    public int getHighestRow() {
	return highestRow;
    }
}
