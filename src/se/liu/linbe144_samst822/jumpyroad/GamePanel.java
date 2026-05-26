package se.liu.linbe144_samst822.jumpyroad;

import se.liu.linbe144_samst822.jumpyroad.entities.AbstractEntity;
import se.liu.linbe144_samst822.jumpyroad.entities.HazardManager;
import se.liu.linbe144_samst822.jumpyroad.entities.Player;
import se.liu.linbe144_samst822.jumpyroad.graphics.TextureManager;

import javax.swing.JPanel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * The central engine and primary display component of the game.
 * Manages the main game loop thread, screen scaling logic, graphics rendering,
 * and orchestrates updates between the LevelManager, Player, and ScoreKeeper.
 */
public class GamePanel extends JPanel implements Runnable
{

    // SCREEN SETTINGS
    /** The native pixel size of a single grid tile before scaling. */
    public static final int ORIGINAL_TILE_SIZE = 32;

    /** The maximum number of tiles visible horizontally across the screen. */
    public static final int MAX_SCREEN_COL = 7;

    /** The maximum number of tiles visible vertically across the screen. */
    public static final int MAX_SCREEN_ROW = 18;

    /** The target Frames Per Second and logic updates per second. */
    public static final int FPS = 60;

    /** The initial vertical scrolling speed in pixels per frame. */
    public static final int INITIAL_CAMERA_SPEED = 1;

    /** The game speed scaling represented sets of rows, when this many is crossed game speed increses */
    public static final int GAME_SPEED_SCALING = 20;

    /** When true game is stopped and "Game Over" is drawn */
    public boolean gameOver = false;

    /** Game over reason desplayed when game is over and ScoreKepper is drawn */
    public String gameOverMessage = "";

    /** The current scaled size of a tile in pixels, calculated based on screen resolution. */
    private int tileSize;

    /** The camera's vertical offset in world-space. Used to calculate relative screen positions. */
    private int cameraOffset = 0;

    /** The vertical scrolling speed in pixels per frame. Calculated based on current score */
    private int cameraSpeed = INITIAL_CAMERA_SPEED;

    /** List of all active dynamic entities (Player, Hazards, etc.) in the game. */
    private List<AbstractEntity> entities = new ArrayList<>();

    /** Manages the calculation and visual display of the player's score. */
    private ScoreKeeper scoreKeeper;

    /** The controller responsible for world generation and spatial logic. */
    private LevelManager levelManager;

    /** The controller responsible for dynamic entities and dangers on the map */
    private HazardManager hazardManager;

    /** The controller responsible for all tile textures to reduse lag */
    private TextureManager textureManager = new TextureManager();

    /** The primary execution thread for the game loop. */
    private volatile Thread gameTread = null;

    /** The player object of the game */
    private Player player = null;

    private final static Random RANDOM = new Random();


    /**
     * Initializes the panel settings, calculates screen scaling, and
     * instantiates core game components and entities.
     */
    public GamePanel() {
	calculateScreenSettings();
	//this.setBackground(Color.pink);
	this.setDoubleBuffered(true); // To increse preformance

	hazardManager = new HazardManager(this);

	levelManager = new LevelManager(this, RANDOM);

	player = new Player(this, tileSize * (MAX_SCREEN_COL / 2),
				   tileSize * (MAX_SCREEN_ROW / 2 - 1), tileSize, tileSize, 8);
	entities.add(player);

	scoreKeeper = new ScoreKeeper(this, player);

	GameLogger.LOGGER.info("GamePanel created, resolution calculated. Tilezise: " + tileSize);

	KeyHandler keyHandler = new KeyHandler(player);
	keyHandler.setUpKeyBindings(this);
    }


    /**
     * Instantiates and starts the main game loop thread.
     */
    public void startGameTread(){
	gameTread = new Thread(this);
	gameTread.start();
	GameLogger.LOGGER.info("Main loop (GameThread) started.");
    }

    /**
     * Calculates the optimal window dimensions based on the user's physical screen size.
     * Applies integer scaling to ensure pixel art remains perfectly square and undistorted.
     *
     * @return The calculated dimensions for the game window.
     */
    @Override public Dimension getPreferredSize() {

	int scaledWidth = tileSize * MAX_SCREEN_COL;
	int scaledHeight = tileSize * MAX_SCREEN_ROW;

	return new Dimension(scaledWidth, scaledHeight);
    }

    /**
     * Calculates the optimal tileSize based on the user's monitor resolution
     * to ensure the game occupies a consistent portion of the screen.
     */
    private void calculateScreenSettings(){
	/*
	Calculate the scaled size that GamePanel should be desplayed at
	 */

	Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

	// comments on pixels are for a 2560 * 1440 screen
	final double usablePercentage = 0.9;
	int usableScreenWidth = (int) (screenSize.width * usablePercentage); // 2304 pixels
	int usableScreenHeight = (int) (screenSize.height * usablePercentage); // 1296 pixels

	int widthScale = usableScreenWidth / MAX_SCREEN_COL; // 329 pixels
	int heightScale = usableScreenHeight / MAX_SCREEN_ROW; // 64 pixels

	// Calculate to be multiple of 16 for correct scaling

	int correctScale = Integer.min(widthScale, heightScale);

	tileSize = (correctScale / ORIGINAL_TILE_SIZE) * ORIGINAL_TILE_SIZE;
    }


    public int getTileSize() {
	return tileSize;
    }

    /**
     * The core game loop utilizing a Delta Accumulator approach.
     * Ensures physics and logic (update) run at a consistent speed regardless of frame rate.
     */
    @Override public void run() {
	if (gameOver) {return;}
	final long oneBillion = 1000000000;
	double drawInterval = (double) oneBillion / FPS;
	double delta = 0;
	long lastTime = System.nanoTime();

	while (gameTread != null){

	    long currentTime = System.nanoTime();
	    delta += (currentTime - lastTime) / drawInterval;
	    lastTime = currentTime;

	    if (delta >= 1){
		// update information such as character position and collission
		update();
		//  draw the screen with the updated information
		repaint();
		delta--;
	    }
	}
    }


    /**
     * Updates the internal logic of the game, including camera progression,
     * level generation, entity states, and score tracking.
     */
    public void update(){
	cameraOffset += cameraSpeed;

	levelManager.update();

	hazardManager.update();

	for (AbstractEntity entity : entities){
	    entity.update();
	}

	scoreKeeper.update();

	cameraSpeed = gameOver ? 0 : scoreKeeper.getScore() / GAME_SPEED_SCALING + INITIAL_CAMERA_SPEED;

	// Check if player is to slow = Game Oveer
	if (player.getWorldY() + cameraOffset > this.getHeight()){
	    gameOver("Player was to slow!");
	}

	handleCollisions();
    }

    private void handleCollisions(){
	Rectangle playerHitbox = player.getHitbox();

	for (AbstractEntity entity : hazardManager.getHazards()){
	    if(playerHitbox.intersects(entity.getHitbox())){
		entity.setDirection(null);
		GameLogger.LOGGER.info("Collission detected with: " + entity.getClass().getSimpleName());
		gameOver("You got run over!");
		return;
	    }
	}
    }

    public void gameOver(String reason){
	this.gameOverMessage = reason;
	if (!gameOver){
	    GameLogger.LOGGER.info("Game Over! Reason: " + reason);
	}
	this.gameOver = true;
	this.cameraSpeed = 0;
    }

    /**
     * Renders the game world and all entities.
     * Uses nearest-neighbor interpolation to maintain crisp pixel art visuals.
     * @param g The graphics context to paint onto.
     */
    @Override protected void paintComponent(final Graphics g) {
	super.paintComponent(g);
	Graphics2D g2 = (Graphics2D) g;
	// Ensure scaled pixel art remains crisp instead of becoming blurry
	g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);

	levelManager.draw(g2, cameraOffset);

	hazardManager.draw(g2, cameraOffset);

	for (AbstractEntity entity : entities){
	    entity.draw(g2, cameraOffset);
	}

	scoreKeeper.draw(g);

	Toolkit.getDefaultToolkit().sync();
	g2.dispose();
    }

    public int getCameraSpeed() {
	return cameraSpeed;
    }

    public int getCameraOffset() {
	return cameraOffset;
    }

    public LevelManager getLevelManager() {
	return levelManager;
    }

    public HazardManager getHazardManager() {
	return hazardManager;
    }

    public TextureManager getTextureManager() {
	return textureManager;
    }

    public boolean isGameOver() {
	return gameOver;
    }

    public String getGameOverMessage() {
	return gameOverMessage;
    }
}

