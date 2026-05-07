package se.liu.linbe144_samst822.jumpyroad;

import se.liu.linbe144_samst822.jumpyroad.entities.AbstractEntity;
import se.liu.linbe144_samst822.jumpyroad.entities.Player;

import javax.swing.JPanel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * The core engine and main display component of the game.
 * Handles the main Delta-time game loop, dynamic screen scaling,
 * graphics rendering, and the management of all active game entities.
 */
public class GamePanel extends JPanel implements Runnable
{
    /*
    Contains game loop and is the window where the game is displayed
     */

    // SCREEN SETTINGS
    /** The native pixel size of a single grid tile before scaling. */
    public static final int ORIGINAL_TILE_SIZE = 32; // 16x16 tile

    /** The maximum number of tiles visible horizontally across the screen. */
    public static final int MAX_SCREEN_COL = 7;

    /** The maximum number of tiles visible vertically across the screen. */
    public static final int MAX_SCREEN_ROW = 12;

    /** The target Frames Per Second (and logic updates per second) for the game loop. */
    public static final int FPS = 60;

    private int tileSize;

    /** Cameras Y value relative to the screen <i>(0 is bottom of screen)</i>, used in camera movement */
    private int cameraOffset = 0;

    /** Cameras vertical speed, pixels per frame */
    private int cameraSpeed = 3;

    private List<AbstractEntity> entities = new ArrayList<>();
    private ScoreKeeper scoreKeeper;

    private LevelManager levelManager;
    volatile Thread gameTread = null;

    public GamePanel() {
	calculateScreenSettings();
	//this.setBackground(Color.pink);
	this.setDoubleBuffered(true); // To increse preformance

	levelManager = new LevelManager(this);

	Player duckee = new Player(this, tileSize * (MAX_SCREEN_COL / 2),
				   tileSize * (MAX_SCREEN_ROW / 2 - 1), tileSize, tileSize, 12);
	entities.add(duckee);

	scoreKeeper = new ScoreKeeper(this, duckee);

	KeyHandler keyHandler = new KeyHandler(this, duckee);
    }


    /**
     * Instantiates and starts the main game loop thread.
     */
    public void startGameTread(){
	gameTread = new Thread(this);
	gameTread.start();
	System.out.println("Started thread fome GamePanel");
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
     * Ensures that the physics and game logic (`update`) run consistently
     * at the target FPS, independent of rendering delays.
     */
    @Override public void run() {
	double drawInterval = (double) 1000000000 / FPS;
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
     * Updates the internal logic, position, and physics of all entities.
     * Called strictly by the game loop prior to rendering.
     */
    public void update(){
	cameraOffset += cameraSpeed;

	levelManager.update();

	for (AbstractEntity entity : entities){
	    entity.update();
	}

	scoreKeeper.update();
    }

    /**
     * Draws the current state of the game environment and all entities to the screen.
     * Employs nearest-neighbor interpolation to preserve sharp pixel art edges.
     *
     * @param g The graphics context to paint onto.
     */
    @Override protected void paintComponent(final Graphics g) {
	super.paintComponent(g);
	Graphics2D g2 = (Graphics2D) g;
	// Ensure scaled pixel art remains crisp instead of becoming blurry
	g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);

	levelManager.draw(g2, cameraOffset);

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
}

