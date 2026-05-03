package se.liu.linbe144_samst822.jumpyroad.entities;

import se.liu.linbe144_samst822.jumpyroad.Direction;
import se.liu.linbe144_samst822.jumpyroad.GamePanel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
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
    private BufferedImage currentImage;
    private boolean isJumping = false;
    private int targetX, targetY;
    private int spriteCounter = 0;


    private GamePanel gamePanel;
    private int tileScale;

    public Player(GamePanel gamePanel, final int x, final int y, final int width, final int height, final int speed) {
	super(x, y, width, height, speed);
	this.gamePanel = gamePanel;
	tileScale = gamePanel.getTileSize();

	this.direction = Direction.RIGHT;
	this.hitbox = new Rectangle(x, y, tileScale, tileScale); // temporary untill hitbox handling is implemented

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
     * For the Player, this method selects and draws the appropriate
     * sprite based on the current facing direction.
     * </p>
     *
     * @param g {@inheritDoc}
     */
    @Override public void draw(Graphics g) {
	// g.fillRect(x, y, tileScale, tileScale);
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

	g2.drawImage(currentImage, x, y, tileScale, tileScale, null);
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
	    if (Math.abs(y - targetY) <= speed && Math.abs(x - targetX) <= speed){
		y = targetY;
		x = targetX;
		isJumping = false;
	    }
	    // Otherwise move as normal
	    else{
		switch (direction){
		    case UP 	-> y -= speed;
		    case DOWN 	-> y += speed;
		    case LEFT 	-> x -= speed;
		    case RIGHT 	-> x += speed;
		    case null, default -> System.out.println("Error: player.update.switch");
		}
	    }
	}

	// Keeping hitbox at players location
	hitbox.x = this.x;
	hitbox.y = this.y;

	// Incase a bug appears
	if (!isJumping && ((x % tileScale != 0) || (y % tileScale != 0))){
	    System.out.println("Bugg");
	    System.out.println("tileScale = " + tileScale);
	    System.out.println("isJumping = " + isJumping);
	    System.out.println("x = " + x);
	    System.out.println("targetX = " + targetX);
	    System.out.println("y = " + y);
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
	isJumping = true;
	this.direction = dir;
	switch (dir){
	    case LEFT:
		targetX = x - tileScale;
		targetY = y;
		break;
	    case RIGHT:
		targetX = x + tileScale;
		targetY = y;
		break;
	    case UP:
		targetY = y - tileScale;
		targetX = x;
		break;
	    case DOWN:
		targetY = y + tileScale;
		targetX = x;
		break;
	}
    }
}
