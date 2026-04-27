package se.liu.linbe144_samst822.jumpyroad;

import se.liu.linbe144_samst822.jumpyroad.entities.AbstractEntity;
import se.liu.linbe144_samst822.jumpyroad.entities.Player;
import se.liu.linbe144_samst822.jumpyroad.tiles.AbstractTile;
import se.liu.linbe144_samst822.jumpyroad.tiles.Grass;

import javax.swing.JPanel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class GamePanel extends JPanel implements Runnable
{
    /*
    Contains game loop and is the window where the game is displayed
     */

    // SCREEN SETTINGS
    public static final int ORIGINAL_TILE_SIZE = 32; // 16x16 tile

    public static final int MAX_SCREEN_COL = 7;
    public static final int MAX_SCREEN_ROW = 12;

    public static final int FPS = 60;


    private static int tileSize = 96;

    private List<AbstractEntity> entities = new ArrayList<>();
    private Board board = new Board(this);

    Thread gameTread = null;

    Grass grass;


    public GamePanel() {
	getPreferredSize();
	//this.setBackground(Color.pink);
	this.setDoubleBuffered(true); // To increse preformance

	Player duckee = new Player(this, getTileSize(), getTileSize(), getTileSize(), getTileSize(), 12);
	entities.add(duckee);

	KeyHandler keyHandler = new KeyHandler(this, duckee);
	grass = new Grass(false, 0, 0);
    }

    public void startGameTread(){
	gameTread = new Thread(this);
	gameTread.start();
	System.out.println("Started thread fome GamePanel");
    }

    @Override public Dimension getPreferredSize() {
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
	System.out.println("Scale = " + (correctScale / ORIGINAL_TILE_SIZE));
	setTileSize((correctScale / ORIGINAL_TILE_SIZE) * ORIGINAL_TILE_SIZE);
	int scaledWidth = tileSize * MAX_SCREEN_COL;
	int scaledHeight = tileSize * MAX_SCREEN_ROW;

	return new Dimension(scaledWidth, scaledHeight);
    }

    public static void setTileSize(final int tileSize) {
	GamePanel.tileSize = tileSize;
    }

    public static int getTileSize() {

	return tileSize;
    }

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

    public void update(){
	// Update all logic inside GamePanel
	for (AbstractEntity entity : entities){
	    entity.update();
	}
    }

    @Override protected void paintComponent(final Graphics g) {
	super.paintComponent(g);
	Toolkit.getDefaultToolkit().sync();

	board.draw(g);

	for (AbstractEntity entity : entities){
	    entity.draw(g);
	}


    }


}
