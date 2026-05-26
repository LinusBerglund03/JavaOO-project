package se.liu.linbe144_samst822.jumpyroad.entities;

import se.liu.linbe144_samst822.jumpyroad.Direction;
import se.liu.linbe144_samst822.jumpyroad.GameLogger;
import se.liu.linbe144_samst822.jumpyroad.GamePanel;
import se.liu.linbe144_samst822.jumpyroad.graphics.SpriteSheet;
import se.liu.linbe144_samst822.jumpyroad.tiles.TileTypes;

import java.awt.*;
import java.awt.image.BufferedImage;

/**
 * Represents the player-controlled character (Duckee) in the game.
 * Handles the logic for grid-based movement (jumping), hitbox
 * management, rendering the correct directional sprites, and tracking progress.
 * <p>
 * Coordinates directly with the {@link LevelManager} to validate movement
 * intentions against the physical world geometry before executing a jump.
 * </p>
 */
public class Player extends AbstractEntity
{
    private static final String IDLE_SHEET_PATH = "/images/player/16x16 Idle-Sheet.png";
    private static final String JUMP_SHEET_PATH = "/images/player/16x16 Jump-Sheet.png";
    private static final int SPRITE_SIZE = 24;

    /** The number of frames in the idle animation sequence. */
    private static final int IDLE_FRAME_COUNT = 4;

    /** The number of frames in the jumping/moving animation sequence. */
    private static final int MOVE_FRAME_COUNT = 3;



    /** Indicates if the player is currently interpolating (sliding) between grid tiles.
     * Blocks further input until the movement is complete.
     */
    private boolean isJumping = false;

    /** The exact world coordinates the player is attempting to reach during a jump. */
    private int targetX, targetY;

    /** The absolute world-Y coordinate where the player originally spawned, acting as the score baseline. */
    private int startingY;


    public Player(GamePanel gamePanel, final int x, final int y, final int width, final int height, final int speed) {
	super(gamePanel, x, y, width, height, speed, new Rectangle(x, y, width, height), Direction.UP);
	startingY = y;

	loadEntitySprites();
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
	updateAnimation();
	final double speedScaling = 1.3;

	speed = 1 + (int) Math.pow(gamePanel.getCameraSpeed(), speedScaling);

	// Movement animation
	if (isJumping){
	    // Check if we are close enough to snap to the target grid coordinates
	    if (Math.abs(worldCoordinate.y - targetY) <= speed && Math.abs(worldCoordinate.x - targetX) <= speed){
		worldCoordinate.y = targetY;
		worldCoordinate.x = targetX;
		isJumping = false;
	    }
	    // Otherwise move as normal
	    else{
		switch (direction){
		    case UP 	-> worldCoordinate.y -= speed;
		    case DOWN 	-> worldCoordinate.y += speed;
		    case LEFT 	-> worldCoordinate.x -= speed;
		    case RIGHT 	-> worldCoordinate.x += speed;
		    case null, default -> System.out.println("Error: player.update.switch");
		}
	    }

	    // Collision handler for tiles without collision but with events (water)
	    TileTypes currentTile = gamePanel.getLevelManager().getTileTypeAt(this.worldCoordinate.x, this.worldCoordinate.y);

	    switch (currentTile){
		case WATER: {
		    gamePanel.gameOver("Player jumped in water!");
		    break;
		}
		case null, default:{

		    break;
		}
	    }
	} else {
	    setPlayerAction(Action.IDLE);
	}

	// Keeping hitbox at players location
	hitbox.x = this.worldCoordinate.x;
	hitbox.y = this.worldCoordinate.y;




	// Incase a bug appears
	if (!isJumping && ((worldCoordinate.x % tileSize != 0) || (worldCoordinate.y % tileSize != 0))){
	    System.out.println("Bugg");
	    System.out.println("tileScale = " + tileSize);
	    System.out.println("isJumping = " + isJumping);
	    System.out.println("x = " + worldCoordinate.x);
	    System.out.println("targetX = " + targetX);
	    System.out.println("y = " + worldCoordinate.y);
	    System.out.println("targetY = " + targetY);
	    System.out.println("speed = " + speed);
	    System.exit(1);
	}
    }

    /**
     * Initializes and loads the sprite animations for the entity.
     */
    protected void loadEntitySprites() {
	SpriteSheet playerIdleSheet = new SpriteSheet(IDLE_SHEET_PATH, SPRITE_SIZE);
	SpriteSheet playerJumpSheet = new SpriteSheet(JUMP_SHEET_PATH, SPRITE_SIZE);



	for (int row = 0; row < Direction.values().length; row++) {
	    idleAnimations.put(Direction.values()[row],
			       extractFrames(playerIdleSheet, row, IDLE_FRAME_COUNT));
	}



	for (int row = 0; row < Direction.values().length; row++) {
	    moveAnimations.put(Direction.values()[row],
			       extractFrames(playerJumpSheet, row, MOVE_FRAME_COUNT));
	}

    }

    /**
     * Helper method to extract a sequence of animation frames from a specific row.
     *
     * @param sheet      The SpriteSheet to extract from.
     * @param row        The row index on the sprite sheet.
     * @param frameCount The number of frames to extract from left to right.
     * @return An array of BufferedImages representing the animation sequence.
     */
    private BufferedImage[] extractFrames(SpriteSheet sheet, int row, int frameCount) {
	BufferedImage[] frames = new BufferedImage[frameCount];

	for (int col = 0; col < frameCount; col++) {
	    frames[col] = sheet.getSprite(col, row);
	}

	return frames;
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
    public void move(final Direction dir) {
	// Initiate movment and start the jump to that tile,
	// calls update to smoothly move it there
	if (isJumping) {return;}

	int nextX = worldCoordinate.x;
	int nextY = worldCoordinate.y;

	switch (dir){

	    case LEFT:{
		nextX = worldCoordinate.x - tileSize;
		break;
	    }
	    case RIGHT: {
		nextX = worldCoordinate.x + tileSize;
		break;
	    }
	    case UP: {
		nextY = worldCoordinate.y - tileSize;
		break;
	    }
	    case DOWN: {
		nextY = worldCoordinate.y + tileSize;
		break;
	    }
	}

	// Tile is blocked
	if (gamePanel.getLevelManager().isTileBlocked(nextX,nextY)){
	    this.direction = dir;
	    GameLogger.LOGGER.info("Player tried to jump towards blocked tile: " + dir);
	} else{
	    targetX = nextX;
	    targetY = nextY;
	    this.direction = dir;
	    isJumping = true;
	    setPlayerAction(Action.MOVE);
	    GameLogger.LOGGER.info("Player jumped towards direction: " + dir);
	}
    }

    public int getStartingY() {
	return startingY;
    }

    public boolean getIsJumping() {
	return isJumping;
    }
}
