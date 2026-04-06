package se.liu.linbe144_samst822.jumpyroad;

import javax.swing.JPanel;
import java.awt.*;

public class GamePanel extends JPanel implements Runnable
{
    /*
    Contains game loop and is the window where the game is displayed
     */

    // SCREEN SETTINGS
    public static final int ORIGINAL_TILE_SIZE = 16; // 16x16 tile

    public static final int MAX_SCREEN_COL = 7;
    public static final int MAX_SCREEN_ROW = 12;


    private int tileScale;

    Thread gameTread = null;


    public GamePanel() {
	this.setBackground(Color.pink);
	this.setDoubleBuffered(true); // To increse preformance
    }

    public void startGameTread(){
	gameTread = new Thread(this);
	gameTread.start();
	System.out.println("Started thread fome GamePanel");
    }

    @Override public Dimension getPreferredSize() {
	// Calculate the scaled size that GamePanel should be desplayed at
	Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

	// comments on pixels are for a 2560 * 1440 screen
	final double usablePercentage = 0.9;
	int usableScreenWidth = (int) (screenSize.width * usablePercentage); // 2304 pixels
	int usableScreenHeight = (int) (screenSize.height * usablePercentage); // 1296 pixels

	int widthScale = usableScreenWidth / MAX_SCREEN_COL; // 329 pixels
	int heightScale = usableScreenHeight / MAX_SCREEN_ROW; // 64 pixels

	tileScale = Integer.min(widthScale, heightScale);
	int scaledWidth = tileScale * MAX_SCREEN_COL;
	int scaledHeight = tileScale * MAX_SCREEN_ROW;

	return new Dimension(scaledWidth, scaledHeight);
    }

    public int getTileScale() {
	return tileScale;
    }

    @Override public void run() {

	// To be implemented:
	// 1 UPDATE: update information such as character position and collission
	update();
	// 2 DRAW: draw the screen with the updated information
	repaint();
    }

    public void update(){
	// Update all logic inside GamePanel
    }

    @Override protected void paintComponent(final Graphics g) {
	super.paintComponent(g);

	Graphics2D g2 = (Graphics2D) g;
	g2.setColor(Color.YELLOW);
	g2.fillRect(10, 10, 100, 100);

	g2.dispose();
    }


}
